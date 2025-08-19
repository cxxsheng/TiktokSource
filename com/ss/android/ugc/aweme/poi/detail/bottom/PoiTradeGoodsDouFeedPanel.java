package com.ss.android.ugc.aweme.poi.detail.bottom;

import X.AnonymousClass0198;
import X.C1002310c54;
import X.C1532100prZ;
import X.C1682840tmh;
import X.C16D1;
import X.C16D3;
import X.C16D4;
import X.C16D5;
import X.C16DD;
import X.C16DJ;
import X.C16EF;
import X.C20779816Cz;
import X.InterfaceC20742615zR;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.feed.ui.bottom.widget.helper.PoiFeedHelper;
import com.ss.android.ugc.aweme.feed.utils.TradeDouDurationManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.dou.ui.PoiInnerListModalViewDialogFragment;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedPoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedResStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiRankFeedStyle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class PoiTradeGoodsDouFeedPanel implements C16EF {
    public InterfaceC20742615zR LIZ;
    public boolean LIZIZ;
    public ViewGroup LIZJ;
    public Context LIZLLL;
    public final long LJ;
    public PoiInnerListModalViewDialogFragment LJFF;
    public String LJI;
    public final C16DD LJII;
    public boolean LJIIIIZZ;

    @Override // X.C16EF
    public final void LIZ() {
    }

    @Override // X.C16EF
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.C16EF
    public final void LIZJ(PoiStruct poiStruct) {
    }

    @Override // X.C16EF
    public final void LIZLLL(boolean z) {
    }

    @Override // X.C16EF
    public final boolean LJ() {
        return true;
    }

    @Override // X.C16EF
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // X.C16EF
    public final Object LJI() {
        return this.LIZJ;
    }

    public final int LJIIJJI() {
        FeedParam feedParamLJJLJLI;
        PoiFeedParam poiFeedParam;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
        if (interfaceC20742615zR != null && (feedParamLJJLJLI = interfaceC20742615zR.LJJLJLI()) != null && (poiFeedParam = feedParamLJJLJLI.getPoiFeedParam()) != null) {
            return poiFeedParam.getSceneType();
        }
        return 10;
    }

    @Override // X.C16EF
    public final void LJIIIIZZ() {
        int sceneType;
        ViewGroup viewGroup;
        FeedParam feedParamLJJLJLI;
        PoiFeedParam poiFeedParam;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
        Object objLJIILL = null;
        if (interfaceC20742615zR != null) {
            objLJIILL = interfaceC20742615zR.LJIILL();
        }
        if (!(objLJIILL instanceof C20779816Cz)) {
            return;
        }
        InterfaceC20742615zR interfaceC20742615zR2 = this.LIZ;
        if (interfaceC20742615zR2 != null && (feedParamLJJLJLI = interfaceC20742615zR2.LJJLJLI()) != null && (poiFeedParam = feedParamLJJLJLI.getPoiFeedParam()) != null) {
            sceneType = poiFeedParam.getSceneType();
        } else {
            sceneType = 10;
        }
        if (PoiFeedHelper.LIZJ(sceneType) && ((C20779816Cz) objLJIILL).j.size() > 0 && (viewGroup = this.LIZJ) != null) {
            viewGroup.setVisibility(0);
        }
    }

    @Override // X.C16EF
    public final void LJIIJ() {
        FeedParam feedParamLJJLJLI;
        PoiFeedParam poiFeedParam;
        Integer mTradeInnerFeedUIExp;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
        if (interfaceC20742615zR != null && (feedParamLJJLJLI = interfaceC20742615zR.LJJLJLI()) != null && (poiFeedParam = feedParamLJJLJLI.getPoiFeedParam()) != null && Intrinsics.areEqual(poiFeedParam.getMIsInnerFeedAutoPopUp(), Boolean.TRUE)) {
            Lazy lazy = PoiFeedHelper.LIZ;
            if (PoiFeedHelper.LIZJ(poiFeedParam.getSceneType()) || (mTradeInnerFeedUIExp = poiFeedParam.getMTradeInnerFeedUIExp()) == null || mTradeInnerFeedUIExp.intValue() != 0) {
                LJIILIIL(null, ProfileManager.VERSION);
            }
        }
    }

    @Override // X.C16EF
    public final void onDestroyView() {
        String awemeId;
        String mTradeOuterGroupType;
        FeedParam feedParamLJJLJLI;
        PoiFeedParam poiFeedParam;
        FeedParam feedParamLJJLJLI2;
        PoiFeedParam poiFeedParam2;
        EventBusWrapper.unregister(this);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LJI);
        eventMapBuilderNewBuilder.appendParam("stay_duration", jElapsedRealtime);
        InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
        if (interfaceC20742615zR != null && (feedParamLJJLJLI2 = interfaceC20742615zR.LJJLJLI()) != null && (poiFeedParam2 = feedParamLJJLJLI2.getPoiFeedParam()) != null) {
            awemeId = poiFeedParam2.getAwemeId();
        } else {
            awemeId = null;
        }
        eventMapBuilderNewBuilder.appendParam("outer_group_id", awemeId);
        InterfaceC20742615zR interfaceC20742615zR2 = this.LIZ;
        if (interfaceC20742615zR2 != null && (feedParamLJJLJLI = interfaceC20742615zR2.LJJLJLI()) != null && (poiFeedParam = feedParamLJJLJLI.getPoiFeedParam()) != null) {
            mTradeOuterGroupType = poiFeedParam.getMTradeOuterGroupType();
        } else {
            mTradeOuterGroupType = null;
        }
        eventMapBuilderNewBuilder.appendParam("outer_group_type", mTradeOuterGroupType);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("inner_page_stay_time", mapBuilder);
        TradeDouDurationManager.LJFF = 0L;
        TradeDouDurationManager.LJI = 0L;
        TradeDouDurationManager.LJ = 0L;
        TradeDouDurationManager.LJIIIZ = 0;
        TradeDouDurationManager.LJII = "";
        TradeDouDurationManager.LJIIJ = 0;
        TradeDouDurationManager.LJIIIIZZ = "";
        C16D1.LIZ.setValue(null);
        C16DJ.LIZIZ = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C16EF
    public final void LJII() {
        View view;
        C1682840tmh c1682840tmh;
        ViewGroup.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        Fragment fragmentLJ;
        String mTradeInnerFeedSubtile;
        FeedParam feedParamLJJLJLI;
        PoiFeedParam poiFeedParam;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
        if (interfaceC20742615zR != null) {
            Lazy lazy = PoiFeedHelper.LIZ;
            boolean zLIZJ = PoiFeedHelper.LIZJ(LJIIJJI());
            ViewGroup.LayoutParams layoutParams3 = null;
            if (!zLIZJ) {
                InterfaceC20742615zR interfaceC20742615zR2 = this.LIZ;
                if (interfaceC20742615zR2 != null && (feedParamLJJLJLI = interfaceC20742615zR2.LJJLJLI()) != null && (poiFeedParam = feedParamLJJLJLI.getPoiFeedParam()) != null) {
                    mTradeInnerFeedSubtile = poiFeedParam.getMTradeInnerFeedSubtile();
                } else {
                    mTradeInnerFeedSubtile = null;
                }
                LJIIL(mTradeInnerFeedSubtile);
            }
            InterfaceC20742615zR interfaceC20742615zR3 = this.LIZ;
            if (interfaceC20742615zR3 != null && (fragmentLJ = interfaceC20742615zR3.LJ()) != null) {
                view = fragmentLJ.getView();
            } else {
                view = null;
            }
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) view;
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.txa);
            this.LIZJ = viewGroup2;
            if (viewGroup2 != null) {
                return;
            }
            if (zLIZJ) {
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C16D5 c16d5 = new C16D5(context, interfaceC20742615zR.LJJLJLI());
                c16d5.setId(R.id.txa);
                SceneContextHookUtil.setViewInvokePoint(c16d5, "com.ss.android.ugc.aweme.poi.detail.bottom.PoiTradeGoodsDouFeedPanel.showBottomView()");
                c16d5.LIZIZ(this.LJII);
                c16d5.setClickFuc(new ALambdaS873S0100000_42(this, 466));
                c1682840tmh = c16d5;
            } else {
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1682840tmh c1682840tmh2 = new C1682840tmh(context2, interfaceC20742615zR.LJJLJLI());
                c1682840tmh2.setId(R.id.txa);
                SceneContextHookUtil.setViewInvokePoint(c1682840tmh2, "com.ss.android.ugc.aweme.poi.detail.bottom.PoiTradeGoodsDouFeedPanel.showBottomView()");
                c1682840tmh2.LIZIZ();
                c1682840tmh2.setClickFuc(new ALambdaS873S0100000_42(this, 467));
                c1682840tmh = c1682840tmh2;
            }
            this.LIZJ = c1682840tmh;
            interfaceC20742615zR.LJLL();
            ViewGroup viewGroup3 = this.LIZJ;
            if (viewGroup instanceof RelativeLayout) {
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(UIUtils.getScreenWidth(viewGroup.getContext()), -2);
                layoutParams4.addRule(12);
                layoutParams = layoutParams4;
            } else if (viewGroup instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(UIUtils.getScreenWidth(viewGroup.getContext()), -2);
                layoutParams5.gravity = 80;
                layoutParams = layoutParams5;
            } else {
                layoutParams = new ViewGroup.LayoutParams(UIUtils.getScreenWidth(viewGroup.getContext()), -2);
            }
            viewGroup.addView(viewGroup3, layoutParams);
            ViewGroup viewGroup4 = this.LIZJ;
            if (viewGroup4 != null) {
                layoutParams3 = viewGroup4.getLayoutParams();
            }
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.bottomMargin = DimensUtilKt.getDp(Float.valueOf(6.0f));
            }
        }
    }

    @Override // X.C16EF
    public final void LJFF(InterfaceC20742615zR panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZ = panel;
        EventBusWrapper.register(this);
    }

    public PoiTradeGoodsDouFeedPanel(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.LIZIZ = true;
        this.LJ = SystemClock.elapsedRealtime();
        this.LJI = "dou_discount_video_page";
        this.LJII = new C16DD();
        this.LJIIIIZZ = true;
    }

    public final void LJIIL(String str) {
        DmtTextView dmtTextViewLJJIJ;
        ViewGroup viewGroupLJJIIJ;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
        if (interfaceC20742615zR != null) {
            dmtTextViewLJJIJ = interfaceC20742615zR.LJJIJ();
        } else {
            dmtTextViewLJJIJ = null;
        }
        if (str != null) {
            if (dmtTextViewLJJIJ != null) {
                dmtTextViewLJJIJ.setVisibility(0);
            }
            InterfaceC20742615zR interfaceC20742615zR2 = this.LIZ;
            if (interfaceC20742615zR2 != null && (viewGroupLJJIIJ = interfaceC20742615zR2.LJJIIJ()) != null) {
                viewGroupLJJIIJ.setVisibility(0);
            }
            if (dmtTextViewLJJIJ != null) {
                dmtTextViewLJJIJ.setText(str);
            }
        }
    }

    @Subscribe
    public final void updateTopAwemeSize(C16D4 event) {
        boolean z;
        DmtTextView dmtTextViewLJJJJLI;
        ConstraintLayout constraintLayoutLJZL;
        C1682840tmh c1682840tmh;
        Intrinsics.checkNotNullParameter(event, "event");
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null && viewGroup.getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        Aweme awemeLJIL = null;
        if (z) {
            ViewGroup viewGroup2 = this.LIZJ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
            if (interfaceC20742615zR != null) {
                awemeLJIL = interfaceC20742615zR.LJIL();
            }
            ViewGroup viewGroup3 = this.LIZJ;
            if ((viewGroup3 instanceof C1682840tmh) && (c1682840tmh = (C1682840tmh) viewGroup3) != null) {
                c1682840tmh.setMCurAweme(awemeLJIL);
            }
        }
        if (!TextUtils.isEmpty(event.LIZ)) {
            InterfaceC20742615zR interfaceC20742615zR2 = this.LIZ;
            if (interfaceC20742615zR2 != null && (constraintLayoutLJZL = interfaceC20742615zR2.LJZL()) != null) {
                constraintLayoutLJZL.setVisibility(0);
            }
            InterfaceC20742615zR interfaceC20742615zR3 = this.LIZ;
            if (interfaceC20742615zR3 != null && (dmtTextViewLJJJJLI = interfaceC20742615zR3.LJJJJLI()) != null) {
                dmtTextViewLJJJJLI.setText(event.LIZ);
            }
        }
        String str = event.LIZIZ;
        if (str != null && str.length() != 0) {
            this.LJII.LIZIZ = str;
            PoiInnerListModalViewDialogFragment poiInnerListModalViewDialogFragment = this.LJFF;
            if (poiInnerListModalViewDialogFragment != null) {
                poiInnerListModalViewDialogFragment.setBackGroundImage(str);
            }
        }
    }

    @Override // X.C16EF
    public final void onPageSelected(int i) {
        Object objLJIILL;
        DmtTextView dmtTextViewLJJJJLI;
        ConstraintLayout constraintLayoutLJZL;
        final DmtTextView dmtTextViewLJJLIIIJL;
        ConstraintLayout constraintLayoutLJZL2;
        DmtTextView dmtTextViewLJJLIIIJL2;
        InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
        final PoiRankFeedPoiStruct poiRankFeedPoiStruct = null;
        if (interfaceC20742615zR != null) {
            objLJIILL = interfaceC20742615zR.LJIILL();
        } else {
            objLJIILL = null;
        }
        if (!(objLJIILL instanceof C20779816Cz)) {
            return;
        }
        Lazy lazy = PoiFeedHelper.LIZ;
        if (!PoiFeedHelper.LIZJ(LJIIJJI())) {
            return;
        }
        C20779816Cz c20779816Cz = (C20779816Cz) objLJIILL;
        if (i < ((ArrayList) c20779816Cz.i).size()) {
            Aweme aweme = (Aweme) ((ArrayList) c20779816Cz.i).get(i);
            CopyOnWriteArrayList<PoiRankFeedPoiStruct> rankPoiInfoList = c20779816Cz.j;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            Intrinsics.checkNotNullParameter(rankPoiInfoList, "rankPoiInfoList");
            String aid = aweme.getAid();
            if (aid != null) {
                Iterator it = new ArrayList(rankPoiInfoList).iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    PoiRankFeedPoiStruct poiRankFeedPoiStruct2 = (PoiRankFeedPoiStruct) next;
                    if (Intrinsics.areEqual(poiRankFeedPoiStruct2.getSelectedItemId(), aid)) {
                        poiRankFeedPoiStruct = poiRankFeedPoiStruct2;
                        break;
                    }
                }
            }
        }
        if (poiRankFeedPoiStruct == null) {
            InterfaceC20742615zR interfaceC20742615zR2 = this.LIZ;
            if (interfaceC20742615zR2 != null && (dmtTextViewLJJLIIIJL2 = interfaceC20742615zR2.LJJLIIIJL()) != null) {
                dmtTextViewLJJLIIIJL2.setVisibility(8);
            }
            InterfaceC20742615zR interfaceC20742615zR3 = this.LIZ;
            if (interfaceC20742615zR3 != null && (constraintLayoutLJZL2 = interfaceC20742615zR3.LJZL()) != null) {
                constraintLayoutLJZL2.setVisibility(8);
                return;
            }
            return;
        }
        InterfaceC20742615zR interfaceC20742615zR4 = this.LIZ;
        if (interfaceC20742615zR4 != null && (dmtTextViewLJJLIIIJL = interfaceC20742615zR4.LJJLIIIJL()) != null) {
            String rankIndex = poiRankFeedPoiStruct.getRankIndex();
            if (rankIndex != null && rankIndex.length() != 0) {
                dmtTextViewLJJLIIIJL.setVisibility(0);
                String string = dmtTextViewLJJLIIIJL.getContext().getString(R.string.__res_0x7f116a76);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{rankIndex}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtTextViewLJJLIIIJL.setText(str);
                TimonTransmit.android_view_View_post(dmtTextViewLJJLIIIJL, new Runnable() { // from class: X.0kSj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String internalFlowStartColor;
                        PoiRankFeedStyle rankFeedStyle = poiRankFeedPoiStruct.getRankFeedStyle();
                        String internalFlowEndColor = null;
                        if (rankFeedStyle != null) {
                            internalFlowStartColor = rankFeedStyle.getInternalFlowStartColor();
                        } else {
                            internalFlowStartColor = null;
                        }
                        PoiRankFeedStyle rankFeedStyle2 = poiRankFeedPoiStruct.getRankFeedStyle();
                        if (rankFeedStyle2 != null) {
                            internalFlowEndColor = rankFeedStyle2.getInternalFlowEndColor();
                        }
                        try {
                            dmtTextViewLJJLIIIJL.getPaint().setShader(new LinearGradient(0.0f, 0.0f, dmtTextViewLJJLIIIJL.getWidth(), dmtTextViewLJJLIIIJL.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(internalFlowStartColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(internalFlowEndColor), Shader.TileMode.CLAMP));
                            dmtTextViewLJJLIIIJL.invalidate();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.de.bot.PoiTradeGoodsDouFeedPanel$updateRankPoiPanelInfo$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(th);
                        }
                    }
                });
            } else {
                dmtTextViewLJJLIIIJL.setVisibility(8);
            }
        }
        InterfaceC20742615zR interfaceC20742615zR5 = this.LIZ;
        if (interfaceC20742615zR5 != null && (constraintLayoutLJZL = interfaceC20742615zR5.LJZL()) != null) {
            constraintLayoutLJZL.setVisibility(0);
        }
        InterfaceC20742615zR interfaceC20742615zR6 = this.LIZ;
        if (interfaceC20742615zR6 != null && (dmtTextViewLJJJJLI = interfaceC20742615zR6.LJJJJLI()) != null) {
            dmtTextViewLJJJJLI.setText(poiRankFeedPoiStruct.getRankShortDesc());
        }
    }

    @Override // X.C16EF
    public final void onViewCreated(View view) {
        DmtTextView dmtTextViewLJJLIIIJL;
        Typeface typefaceCreateFromAsset;
        View viewLJJIIZI;
        Context context = null;
        if (view != null) {
            context = view.getContext();
        }
        this.LIZLLL = context;
        Lazy lazy = PoiFeedHelper.LIZ;
        if (PoiFeedHelper.LIZJ(LJIIJJI())) {
            this.LJI = "poi_video";
            InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
            if (interfaceC20742615zR != null && (viewLJJIIZI = interfaceC20742615zR.LJJIIZI()) != null) {
                viewLJJIIZI.setVisibility(8);
            }
            InterfaceC20742615zR interfaceC20742615zR2 = this.LIZ;
            if (interfaceC20742615zR2 != null && (dmtTextViewLJJLIIIJL = interfaceC20742615zR2.LJJLIIIJL()) != null) {
                dmtTextViewLJJLIIIJL.setIncludeFontPadding(false);
                try {
                    if (AnonymousClass0198.LIZ()) {
                        Response responseLIZ = C1532100prZ.LIZ.LIZ("fonts/DIN-Condensed-Bold-POI-RANK-CUT.ttf").LIZ();
                        if (responseLIZ != null && responseLIZ.isSucceed() && !TextUtils.isEmpty(responseLIZ.getFilePath())) {
                            typefaceCreateFromAsset = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(responseLIZ.getFilePath());
                        } else {
                            return;
                        }
                    } else {
                        typefaceCreateFromAsset = Typeface.createFromAsset(dmtTextViewLJJLIIIJL.getContext().getAssets(), "fonts/DIN-Condensed-Bold-POI-RANK-CUT.ttf");
                    }
                    if (typefaceCreateFromAsset != null) {
                        dmtTextViewLJJLIIIJL.setTypeface(typefaceCreateFromAsset);
                        ViewGroup.LayoutParams layoutParams = dmtTextViewLJJLIIIJL.getLayoutParams();
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(dmtTextViewLJJLIIIJL.getContext(), 4.0f);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.de.bot.poi107", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(th);
                }
            }
        }
    }

    @Subscribe
    public final void updateRankInfo(C16D3 event) {
        Object objLJIILL;
        C16D5 c16d5;
        View viewLJJLIIIJLJLI;
        RelativeLayout relativeLayoutLJJIJL;
        String rankTitle;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC20742615zR interfaceC20742615zR = this.LIZ;
        Aweme awemeLJIL = null;
        if (interfaceC20742615zR != null) {
            objLJIILL = interfaceC20742615zR.LJIILL();
        } else {
            objLJIILL = null;
        }
        if (!(objLJIILL instanceof C20779816Cz) || !TextUtils.equals(((C20779816Cz) objLJIILL).e, event.LIZ)) {
            return;
        }
        C16DD c16dd = this.LJII;
        c16dd.LIZLLL = event.LIZ;
        PoiRankFeedResStruct poiRankFeedResStruct = event.LIZIZ;
        if (poiRankFeedResStruct != null) {
            c16dd.LJ = poiRankFeedResStruct;
        }
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup instanceof C16D5) {
            c16d5 = (C16D5) viewGroup;
        } else {
            c16d5 = null;
        }
        if (c16d5 != null && c16d5.getVisibility() == 8) {
            c16d5.setVisibility(0);
            InterfaceC20742615zR interfaceC20742615zR2 = this.LIZ;
            if (interfaceC20742615zR2 != null) {
                awemeLJIL = interfaceC20742615zR2.LJIL();
            }
            c16d5.setMCurAweme(awemeLJIL);
        }
        String str = event.LIZJ;
        if (str != null && str.length() != 0) {
            this.LJII.LIZIZ = str;
            PoiInnerListModalViewDialogFragment poiInnerListModalViewDialogFragment = this.LJFF;
            if (poiInnerListModalViewDialogFragment != null) {
                poiInnerListModalViewDialogFragment.setBackGroundImage(str);
            }
        }
        PoiRankFeedResStruct poiRankFeedResStruct2 = this.LJII.LJ;
        if (poiRankFeedResStruct2 != null && (rankTitle = poiRankFeedResStruct2.getRankTitle()) != null) {
            this.LJII.LIZJ = rankTitle;
            PoiInnerListModalViewDialogFragment poiInnerListModalViewDialogFragment2 = this.LJFF;
            if (poiInnerListModalViewDialogFragment2 != null) {
                poiInnerListModalViewDialogFragment2.updateTitle(rankTitle);
            }
            LJIIL(rankTitle);
        }
        PoiInnerListModalViewDialogFragment poiInnerListModalViewDialogFragment3 = this.LJFF;
        if (poiInnerListModalViewDialogFragment3 != null) {
            poiInnerListModalViewDialogFragment3.updateFloatIcon(this.LJII.LJ);
        }
        if (c16d5 != null) {
            c16d5.LIZIZ(this.LJII);
        }
        if (this.LJIIIIZZ) {
            onPageSelected(0);
            InterfaceC20742615zR interfaceC20742615zR3 = this.LIZ;
            if (interfaceC20742615zR3 != null && (relativeLayoutLJJIJL = interfaceC20742615zR3.LJJIJL()) != null) {
                relativeLayoutLJJIJL.setVisibility(0);
            }
            InterfaceC20742615zR interfaceC20742615zR4 = this.LIZ;
            if (interfaceC20742615zR4 != null && (viewLJJLIIIJLJLI = interfaceC20742615zR4.LJJLIIIJLJLI()) != null) {
                viewLJJLIIIJLJLI.setVisibility(0);
            }
            this.LJIIIIZZ = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd A[PHI: r2
      0x00cd: PHI (r2v13 java.lang.String) = (r2v2 java.lang.String), (r2v14 java.lang.String) binds: [B:52:0x00cb, B:50:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.detail.bottom.PoiTradeGoodsDouFeedPanel.LJIILIIL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    @Override // X.C16EF
    public final void onPageScrolled(int i, float f, int i2) {
        if (this.LIZIZ && f == 0.0f && i2 == 0) {
            onPageSelected(i);
            this.LIZIZ = false;
        }
    }
}

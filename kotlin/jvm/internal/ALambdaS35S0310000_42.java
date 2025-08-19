package kotlin.jvm.internal;

import X.C20618315fO;
import X.C20620115fg;
import X.C20685515qE;
import X.C2226408h9;
import X.C756090TeW;
import X.InterfaceC20723815wP;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS18S0200000_4;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.shopping.deepfeed.action.DeepFeedProductActionHelper;
import com.bytedance.android.shopping.infeed.action.InFeedProductActionHelperV2;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.component.PoiRateEntryScoreIconView;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPCreateMixOldLongPressPanelModule;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.poi.ui.detail.component.PoiCommentLayout;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ALambdaS35S0310000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS35S0310000_42 aLambdaS35S0310000_42, Object obj) {
        final PoiCommentLayout poiCommentLayout = (PoiCommentLayout) aLambdaS35S0310000_42.l2;
        final PoiDetail poiDetail = (PoiDetail) aLambdaS35S0310000_42.l0;
        final boolean z = aLambdaS35S0310000_42.z3;
        final C2226408h9 c2226408h9 = (C2226408h9) aLambdaS35S0310000_42.l1;
        ThreadUtils.runOnUiThread(new Runnable(poiDetail, z, c2226408h9) { // from class: X.1616
            public CallbackRunnable _d_p;
            public final /* synthetic */ PoiDetail b;
            public final /* synthetic */ C2226408h9 c;

            {
                this.c = c2226408h9;
            }

            /* JADX WARN: Type inference failed for: r2v4, types: [X.05Cu, com.ss.android.ugc.aweme.common.adapter.BaseAdapter] */
            @Override // java.lang.Runnable
            public final void run() {
                PoiTagRateCardStruct poiTagRateCardStruct;
                boolean z2;
                String smallPrompt;
                String desc;
                List<PoiTagRateGradeStruct> rateGrade;
                Typeface typeface;
                TextView textView;
                List<PoiTagRateCardExpGroupStruct> expGroups;
                List<PoiTagRateGradeStruct> rateGrade2;
                PoiTagRateCardStruct poiTagRateCardStruct2;
                String couponDesc;
                final PoiCommentLayout poiCommentLayout2 = this.a;
                PoiDetail poiDetail2 = this.b;
                C2226408h9 c2226408h92 = this.c;
                if (poiDetail2 == null) {
                    poiCommentLayout2.getClass();
                    return;
                }
                poiCommentLayout2.c = poiDetail2;
                PoiExtension poiExtension = poiDetail2.poiExtension;
                if (poiExtension != null) {
                    poiTagRateCardStruct = poiExtension.poiTagRateCardStruct;
                } else {
                    poiTagRateCardStruct = null;
                }
                if (poiTagRateCardStruct != null && (couponDesc = poiTagRateCardStruct.getCouponDesc()) != null && couponDesc.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                poiCommentLayout2.k = z2;
                TextView textView2 = (TextView) poiCommentLayout2.LIZ(R.id.tw2);
                if (poiTagRateCardStruct != null) {
                    smallPrompt = poiTagRateCardStruct.getSmallPrompt();
                } else {
                    smallPrompt = null;
                }
                textView2.setText(smallPrompt);
                TextView textView3 = (TextView) poiCommentLayout2.LIZ(R.id.tws);
                if (poiTagRateCardStruct != null) {
                    desc = poiTagRateCardStruct.getDesc();
                } else {
                    desc = null;
                }
                textView3.setText(desc);
                ?? r2 = new BaseAdapter<PoiTagRateGradeStruct>(poiCommentLayout2.g) { // from class: X.05Cu
                    public final Function1<Integer, Unit> x;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
                        this.x = clickListener;
                        this.mShowFooter = false;
                    }

                    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                        Context context;
                        if (viewGroup != null) {
                            context = viewGroup.getContext();
                        } else {
                            context = null;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d291a, viewGroup, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1257304pE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
                    }

                    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
                    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.ui.detail.adapter.PoiCommentAdapter.PoiCommentViewHolder");
                        C1257304pE c1257304pE = (C1257304pE) viewHolder;
                        Object obj2 = this.mItems.get(i);
                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                        PoiTagRateGradeStruct struct = (PoiTagRateGradeStruct) obj2;
                        c1257304pE.getClass();
                        Intrinsics.checkNotNullParameter(struct, "struct");
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1257304pE.itemView, R.id.twx)).setText(struct.text);
                        FrescoHelper.LJIIJJI(struct.unSelectUri, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1257304pE.itemView, R.id.tww));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1257304pE.itemView, new ACListenerS16S0200000_2(c1257304pE, struct, 1270));
                    }
                };
                poiCommentLayout2.j = r2;
                if (poiTagRateCardStruct != null) {
                    rateGrade = poiTagRateCardStruct.getRateGrade();
                } else {
                    rateGrade = null;
                }
                r2.setData(rateGrade);
                RecyclerView recyclerView = poiCommentLayout2.n;
                if (recyclerView != null) {
                    recyclerView.setAdapter(poiCommentLayout2.j);
                }
                PoiRateEntryScoreIconView poiRateEntryScoreIconView = poiCommentLayout2.o;
                if (poiRateEntryScoreIconView != null) {
                    float f = 36;
                    poiRateEntryScoreIconView.setItemHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    poiRateEntryScoreIconView.setItemWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    PoiExtension poiExtension2 = poiDetail2.poiExtension;
                    if (poiExtension2 != null && (poiTagRateCardStruct2 = poiExtension2.poiTagRateCardStruct) != null) {
                        expGroups = poiTagRateCardStruct2.getExpGroups();
                    } else {
                        expGroups = null;
                    }
                    poiRateEntryScoreIconView.c = AnonymousClass1618.LJ(expGroups);
                    if (poiTagRateCardStruct != null) {
                        rateGrade2 = poiTagRateCardStruct.getRateGrade();
                    } else {
                        rateGrade2 = null;
                    }
                    poiRateEntryScoreIconView.LIZJ(rateGrade2, poiCommentLayout2.i, poiCommentLayout2.h);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiCommentLayout2.LIZ(R.id.tw3), new ACListenerS18S0200000_4(poiCommentLayout2, poiDetail2, 303));
                poiCommentLayout2.setVisibility(0);
                TimonTransmit.android_view_View_post(poiCommentLayout2, new Runnable() { // from class: X.07ie
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, poiCommentLayout2.getLayoutHeight());
                        valueAnimatorOfInt.setDuration(300L);
                        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(poiCommentLayout2, 148));
                        valueAnimatorOfInt.start();
                    }
                });
                poiCommentLayout2.LIZLLL("show_comment_bar", null);
                poiCommentLayout2.LJ("show_to_comment_entrance", null);
                PoiRepeatTextureBgView poiRepeatTextureBgView = poiCommentLayout2.l;
                if (poiRepeatTextureBgView != null) {
                    Intrinsics.checkNotNull(poiRepeatTextureBgView);
                    PoiUgcUiHelperKt.LJ(poiCommentLayout2, poiRepeatTextureBgView, c2226408h92);
                }
                if (c2226408h92 == null || (typeface = c2226408h92.LJI) == null || (textView = (TextView) poiCommentLayout2.LIZ(R.id.tws)) == null) {
                    return;
                }
                textView.setTypeface(typeface);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0310000_42 aLambdaS35S0310000_42, Object obj) {
        String str;
        ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
        Context context = ((DeepFeedProductActionHelper) aLambdaS35S0310000_42.l2).b;
        if (aLambdaS35S0310000_42.z3) {
            str = "已取消收藏";
        } else {
            str = "添加收藏成功";
        }
        eCHostUIService.showToast(context, str, false, false);
        C20620115fg c20620115fgLJ = ((C20618315fO) aLambdaS35S0310000_42.l1).LJ();
        if (c20620115fgLJ != null) {
            c20620115fgLJ.LIZJ(Boolean.valueOf(!aLambdaS35S0310000_42.z3));
        }
        Function1 function1 = (Function1) aLambdaS35S0310000_42.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!aLambdaS35S0310000_42.z3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0310000_42 aLambdaS35S0310000_42, Object obj) {
        String str;
        InFeedProductActionHelperV2 inFeedProductActionHelperV2 = (InFeedProductActionHelperV2) aLambdaS35S0310000_42.l2;
        if (aLambdaS35S0310000_42.z3) {
            str = "已取消收藏";
        } else {
            str = "添加收藏成功";
        }
        inFeedProductActionHelperV2.getClass();
        UIUtils.displayToast(inFeedProductActionHelperV2.b, str);
        C20620115fg c20620115fgLJ = ((C20618315fO) aLambdaS35S0310000_42.l1).LJ();
        if (c20620115fgLJ != null) {
            c20620115fgLJ.LIZJ(Boolean.valueOf(!aLambdaS35S0310000_42.z3));
        }
        Function1 function1 = (Function1) aLambdaS35S0310000_42.l0;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(!aLambdaS35S0310000_42.z3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS35S0310000_42 aLambdaS35S0310000_42, Object obj) throws JSONException, Resources.NotFoundException {
        String str;
        C756090TeW it = (C756090TeW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC20723815wP interfaceC20723815wP = ((DownloadAction) aLambdaS35S0310000_42.l2).f12333m;
        if (interfaceC20723815wP != null) {
            interfaceC20723815wP.hideSheet();
        }
        String str2 = it.LIZ;
        if (Intrinsics.areEqual(str2, ((Activity) aLambdaS35S0310000_42.l0).getResources().getString(R.string.__res_0x7f117752))) {
            DownloadAction downloadAction = (DownloadAction) aLambdaS35S0310000_42.l2;
            downloadAction.LJIILL(downloadAction.b, (Activity) aLambdaS35S0310000_42.l0, (SharePackage) aLambdaS35S0310000_42.l1, aLambdaS35S0310000_42.z3);
            str = "current_photo";
        } else if (Intrinsics.areEqual(str2, ((Activity) aLambdaS35S0310000_42.l0).getResources().getString(R.string.__res_0x7f117753))) {
            ((DownloadAction) aLambdaS35S0310000_42.l2).LJIILLIIL(aLambdaS35S0310000_42.z3);
            str = "save_as_video";
        } else {
            str = "";
        }
        DownloadAction downloadAction2 = (DownloadAction) aLambdaS35S0310000_42.l2;
        C20685515qE.LIZ(downloadAction2.b.getAwemeType(), downloadAction2.c, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS35S0310000_42 r21, java.lang.Object r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS35S0310000_42.invoke$2(kotlin.jvm.internal.ALambdaS35S0310000_42, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0310000_42(PoiCommentLayout poiCommentLayout, PoiDetail poiDetail, boolean z, C2226408h9 c2226408h9, int i) {
        super(1);
        this.$t = i;
        this.l2 = poiCommentLayout;
        this.l0 = poiDetail;
        this.z3 = z;
        this.l1 = c2226408h9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0310000_42(InFeedProductActionHelperV2 inFeedProductActionHelperV2, InFeedProductActionHelperV2 inFeedProductActionHelperV22, boolean z, C20618315fO c20618315fO, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = inFeedProductActionHelperV2;
        this.z3 = inFeedProductActionHelperV22;
        this.l1 = z;
        this.l0 = c20618315fO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS35S0310000_42(DeepFeedProductActionHelper deepFeedProductActionHelper, DeepFeedProductActionHelper deepFeedProductActionHelper2, boolean z, C20618315fO c20618315fO, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = deepFeedProductActionHelper;
        this.z3 = deepFeedProductActionHelper2;
        this.l1 = z;
        this.l0 = c20618315fO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0310000_42(DownloadAction downloadAction, Activity activity, SharePackage sharePackage, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = downloadAction;
        this.l0 = activity;
        this.l1 = sharePackage;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0310000_42(boolean z, Context context, Integer num, LPPCreateMixOldLongPressPanelModule lPPCreateMixOldLongPressPanelModule, int i) {
        super(1);
        this.$t = i;
        this.z3 = z;
        this.l0 = context;
        this.l1 = num;
        this.l2 = lPPCreateMixOldLongPressPanelModule;
    }
}

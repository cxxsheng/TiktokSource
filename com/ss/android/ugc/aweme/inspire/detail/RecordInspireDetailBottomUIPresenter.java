package com.ss.android.ugc.aweme.inspire.detail;

import X.C2268221DjV;
import X.C424400Gdn;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.setting.InspirationTabAllMaterialsSupportCollection;
import com.ss.android.ugc.aweme.setting.InspireDetailPageShootSameBtnOpt;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public final class RecordInspireDetailBottomUIPresenter extends DetailFeedQPresenter<RecordInspireDetailFeedParam> {
    public final Lazy a;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) this.a.getValue();
        recordInspireBottomPresenterLogic.LJIIJJI = null;
        EventBus.getDefault().unregister(recordInspireBottomPresenterLogic);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordInspireDetailBottomUIPresenter(IDetailFeedContext<RecordInspireDetailFeedParam> context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(310));
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter
    public final void onFirstBind(QModel qModel) {
        String str;
        int i;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SmartCircleImageView smartCircleImageView;
        ViewGroup.LayoutParams layoutParams5;
        super.onFirstBind(qModel);
        RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) this.a.getValue();
        Query query = getQuery();
        recordInspireBottomPresenterLogic.getClass();
        Intrinsics.checkNotNullParameter(query, "query");
        EventBus.getDefault().register(recordInspireBottomPresenterLogic);
        recordInspireBottomPresenterLogic.LIZ = query.find(R.id.lz3).viewNullable();
        recordInspireBottomPresenterLogic.LIZIZ = (SmartCircleImageView) query.find(R.id.lzr).viewNullable();
        recordInspireBottomPresenterLogic.LIZJ = query.find(R.id.lzs).viewNullable();
        recordInspireBottomPresenterLogic.LIZLLL = query.find(R.id.lzw).viewNullable();
        recordInspireBottomPresenterLogic.LJ = query.find(R.id.lzt).viewNullable();
        recordInspireBottomPresenterLogic.LJFF = query.find(R.id.lzy).viewNullable();
        recordInspireBottomPresenterLogic.LJI = (ImageView) query.find(R.id.lzx).viewNullable();
        recordInspireBottomPresenterLogic.LJII = (ImageView) query.find(R.id.lzv).viewNullable();
        recordInspireBottomPresenterLogic.LJIIIIZZ = (ImageView) query.find(R.id.lz0).viewNullable();
        recordInspireBottomPresenterLogic.LJIIIZ = (DuxTextView) query.find(R.id.lzu).viewNullable();
        recordInspireBottomPresenterLogic.LJIIJ = (DuxTextView) query.find(R.id.lzz).viewNullable();
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().isFontScaleMode() && (smartCircleImageView = recordInspireBottomPresenterLogic.LIZIZ) != null && (layoutParams5 = smartCircleImageView.getLayoutParams()) != null) {
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            layoutParams5.width = eCDensityUtil.getDp(24);
            layoutParams5.height = eCDensityUtil.getDp(24);
            SmartCircleImageView smartCircleImageView2 = recordInspireBottomPresenterLogic.LIZIZ;
            if (smartCircleImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartCircleImageView2, layoutParams5);
            }
        }
        if (InspirationTabAllMaterialsSupportCollection.getEnable()) {
            int iDip2Px = (int) UIUtils.dip2Px(36.0f);
            View view = recordInspireBottomPresenterLogic.LIZJ;
            if (view != null && (layoutParams4 = view.getLayoutParams()) != null) {
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams.topMargin = (int) UIUtils.dip2Px(7.0f);
                    marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(6.0f);
                }
                layoutParams4.height = iDip2Px;
                View view2 = recordInspireBottomPresenterLogic.LIZJ;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams4);
                }
            }
            View view3 = recordInspireBottomPresenterLogic.LIZLLL;
            if (view3 != null && (layoutParams3 = view3.getLayoutParams()) != null) {
                layoutParams3.height = iDip2Px;
                View view4 = recordInspireBottomPresenterLogic.LIZLLL;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams3);
                }
            }
            View view5 = recordInspireBottomPresenterLogic.LJ;
            if (view5 != null && (layoutParams2 = view5.getLayoutParams()) != null) {
                layoutParams2.height = iDip2Px;
                View view6 = recordInspireBottomPresenterLogic.LJ;
                if (view6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams2);
                }
            }
            View view7 = recordInspireBottomPresenterLogic.LJFF;
            if (view7 != null && (layoutParams = view7.getLayoutParams()) != null) {
                layoutParams.height = iDip2Px;
                View view8 = recordInspireBottomPresenterLogic.LJFF;
                if (view8 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, layoutParams);
                }
            }
            View view9 = recordInspireBottomPresenterLogic.LIZ;
            if (view9 != null) {
                view9.setVisibility(8);
            }
            View view10 = recordInspireBottomPresenterLogic.LIZJ;
            if (view10 != null) {
                view10.setVisibility(0);
            }
            View view11 = recordInspireBottomPresenterLogic.LJ;
            if (view11 != null) {
                C424400Gdn.LIZIZ(view11, true, true, false);
            }
            View view12 = recordInspireBottomPresenterLogic.LJFF;
            if (view12 != null) {
                InspireDetailPageShootSameBtnOpt inspireDetailPageShootSameBtnOpt = InspireDetailPageShootSameBtnOpt.INSTANCE;
                int value = inspireDetailPageShootSameBtnOpt.getValue();
                if (value != inspireDetailPageShootSameBtnOpt.getDEFAULT() && value != inspireDetailPageShootSameBtnOpt.getINSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_1() && value != inspireDetailPageShootSameBtnOpt.getINSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_2()) {
                    i = R.drawable.__res_0x7f085215;
                } else {
                    i = R.drawable.__res_0x7f085214;
                }
                view12.setBackgroundResource(i);
                C424400Gdn.LIZIZ(view12, false, true, false);
            }
            ImageView imageView = recordInspireBottomPresenterLogic.LJIIIIZZ;
            if (imageView != null) {
                imageView.setImageResource(C424400Gdn.LIZ());
            }
            DuxTextView duxTextView = recordInspireBottomPresenterLogic.LJIIJ;
            if (duxTextView != null) {
                InspireDetailPageShootSameBtnOpt inspireDetailPageShootSameBtnOpt2 = InspireDetailPageShootSameBtnOpt.INSTANCE;
                int value2 = inspireDetailPageShootSameBtnOpt2.getValue();
                if (value2 != inspireDetailPageShootSameBtnOpt2.getDEFAULT() && value2 != inspireDetailPageShootSameBtnOpt2.getINSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_1() && value2 != inspireDetailPageShootSameBtnOpt2.getINSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_2()) {
                    str = "#FF161823";
                } else {
                    str = "#FFFFFF";
                }
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0448  */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r23) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.inspire.detail.RecordInspireDetailBottomUIPresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}

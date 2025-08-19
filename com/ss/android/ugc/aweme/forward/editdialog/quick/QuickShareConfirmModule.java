package com.ss.android.ugc.aweme.forward.editdialog.quick;

import X.C19452010wl;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.IShareStoryService;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.story.ShareStoryServiceImp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class QuickShareConfirmModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "QuickShareConfirmModule";
    }

    public QuickShareConfirmModule() {
        super(R.id.ewt);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QuickShareConfirmPresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        IShareStoryService iShareStoryServiceLIZJ;
        DuxImageView duxImageView;
        String str;
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(context, "context");
        new Object() { // from class: X.0e3c
        }.getClass();
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(R.id.ewd);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "com.ss.android.ugc.aweme.forward.utils.SendLayoutUtil.getNewSendView()");
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f082097));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareStoryService.class, false);
        if (serviceFromMap != null) {
            iShareStoryServiceLIZJ = (IShareStoryService) serviceFromMap;
        } else {
            iShareStoryServiceLIZJ = ShareStoryServiceImp.LIZJ();
        }
        if (Intrinsics.areEqual((Object) null, iShareStoryServiceLIZJ.LIZIZ())) {
            duxImageView = null;
        } else {
            duxImageView = new DuxImageView(context, null, 6, 0);
            duxImageView.setId(R.id.ewb);
            SceneContextHookUtil.setViewInvokePoint(duxImageView, "com.ss.android.ugc.aweme.forward.utils.SendLayoutUtil.getIconView()");
            duxImageView.setImageResource(R.drawable.__res_0x7f082096);
        }
        if (duxImageView != null) {
            float f = 20;
            Integer numLIZJ = C19452010wl.LIZIZ.LIZIZ().LIZJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), LargeFontRule.MAX_130);
            if (numLIZJ != null) {
                iRoundToInt = numLIZJ.intValue();
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            linearLayout.addView(duxImageView, new ViewGroup.LayoutParams(iRoundToInt, iRoundToInt));
        }
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setId(R.id.ewf);
        SceneContextHookUtil.setViewInvokePoint(duxTextView, "com.ss.android.ugc.aweme.forward.utils.SendLayoutUtil.getSendTxtView()");
        if (!TextUtils.isEmpty(null)) {
            str = null;
        } else {
            str = "转发";
        }
        duxTextView.setText(str);
        duxTextView.setTypeface(null, 1);
        duxTextView.setTextColor(-1);
        duxTextView.setTextSize(1, 15.0f);
        duxTextView.setGravity(17);
        C19452010wl.LIZIZ.LIZIZ().LIZIZ(duxTextView, 15, LargeFontRule.MAX_130);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams);
        linearLayout.addView(duxTextView);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        float f2 = 16;
        marginLayoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        marginLayoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams2);
        return linearLayout;
    }
}

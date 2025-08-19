package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import X.C1080810e7g;
import X.C1092220eQ5;
import X.C1092310eQE;
import X.C1092510eQY;
import X.C1656390t62;
import Y.ACListenerS40S0100000_2;
import android.animation.LayoutTransition;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.OptionDescItemLayout;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DanMakuSwitchAction extends OptionAction {
    public final ActionsManager h;
    public final C1656390t62 i;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        LIZ(v);
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        String aid;
        NextLiveData<Boolean> nextLiveData;
        ViewGroup viewGroup;
        int i;
        LinearLayout.LayoutParams layoutParams;
        NextLiveData<Boolean> nextLiveData2;
        ViewGroup viewGroup2;
        int i2;
        Intrinsics.checkNotNullParameter(v, "v");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        String str = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS322S0000000_24.get$arr$(462), AFLambdaS322S0000000_24.get$arr$(463));
        Aweme aweme = this.h.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (iDanmakuServiceLIZ.T(str, aid)) {
            ((OptionDescItemLayout) v).LIZJ(new C1092220eQ5(iDanmakuServiceLIZ.x0(false), R.string.__res_0x7f111a33, 0, 12, 0));
            ActionsManager actionsManager = this.h;
            iDanmakuServiceLIZ.X(actionsManager.b, str, actionsManager.c, "long_press", null, false, true);
            DuxToast.showText(applicationContext, "弹幕已关闭");
            ViewParent parent = v.getParent();
            if ((parent instanceof LinearLayout) && (viewGroup2 = (ViewGroup) parent) != null) {
                int iIndexOfChild = viewGroup2.indexOfChild(v);
                int childCount = viewGroup2.getChildCount();
                if (iIndexOfChild >= 0 && (i2 = iIndexOfChild + 1) < childCount) {
                    LayoutTransition layoutTransition = new LayoutTransition();
                    layoutTransition.setAnimateParentHierarchy(false);
                    layoutTransition.setDuration(250L);
                    viewGroup2.setLayoutTransition(layoutTransition);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup2, i2);
                }
            }
            this.a.LJJJJI();
            C1656390t62 c1656390t62 = this.i;
            if (c1656390t62 != null && (nextLiveData2 = c1656390t62.c) != null) {
                nextLiveData2.postValue(Boolean.FALSE);
                return;
            }
            return;
        }
        ((OptionDescItemLayout) v).LIZJ(new C1092220eQ5(iDanmakuServiceLIZ.x0(true), R.string.__res_0x7f111a34, 0, 12, 0));
        ActionsManager actionsManager2 = this.h;
        iDanmakuServiceLIZ.X(actionsManager2.b, str, actionsManager2.c, "long_press", null, true, true);
        DuxToast.showText(applicationContext, "弹幕已开启");
        Context context = v.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1092510eQY c1092510eQY = new C1092510eQY(new C1092220eQ5(R.drawable.__res_0x7f08138e, R.string.__res_0x7f111a30, 0, 12, 0), new C1080810e7g(this.h));
        OptionDescItemLayout optionDescItemLayout = new OptionDescItemLayout(context, null, 6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(optionDescItemLayout, new ACListenerS40S0100000_2(c1092510eQY, 2146));
        optionDescItemLayout.setBackgroundResource(R.drawable.__res_0x7f0812ba);
        optionDescItemLayout.LIZJ(c1092510eQY.a);
        ViewParent parent2 = v.getParent();
        if ((parent2 instanceof LinearLayout) && (viewGroup = (ViewGroup) parent2) != null) {
            int iIndexOfChild2 = viewGroup.indexOfChild(v);
            int childCount2 = viewGroup.getChildCount();
            if (iIndexOfChild2 >= 0 && (i = iIndexOfChild2 + 1) <= childCount2) {
                LayoutTransition layoutTransition2 = new LayoutTransition();
                layoutTransition2.setAnimateParentHierarchy(false);
                layoutTransition2.setDuration(250L);
                viewGroup.setLayoutTransition(layoutTransition2);
                if (iIndexOfChild2 == childCount2 - 1) {
                    ViewGroup.LayoutParams layoutParams2 = v.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    ((LinearLayout.LayoutParams) layoutParams2).rightMargin = 0;
                }
                if (childCount2 == 4) {
                    Iterator<T> it = ViewKt.getChildren(viewGroup).iterator();
                    while (it.hasNext()) {
                        ViewGroup.LayoutParams layoutParams3 = ((View) it.next()).getLayoutParams();
                        if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams.width = C1092310eQE.LJ;
                            layoutParams.weight = 0.0f;
                        }
                    }
                }
                Intrinsics.checkNotNullExpressionValue(v.getContext(), "getContext(...)");
                viewGroup.addView(optionDescItemLayout, i, C1092310eQE.LIZIZ(UnitUtils.px2dp(UIUtils.getScreenWidth(r1)), childCount2 + 1, i));
            }
        }
        C1656390t62 c1656390t622 = this.i;
        if (c1656390t622 == null || (nextLiveData = c1656390t622.c) == null) {
            return;
        }
        nextLiveData.postValue(Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanMakuSwitchAction(ActionsManager actionsManager, C1656390t62 c1656390t62) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
        this.i = c1656390t62;
    }
}

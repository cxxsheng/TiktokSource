package com.ss.android.ugc.aweme.emoji.emoticonpanel.indicator;

import X.C034K;
import X.C0MDK;
import X.C1740340vHR;
import X.C1741230vIs;
import X.InterfaceC1741420vJB;
import Y.ACListenerS57S0100000_20;
import Y.AComparatorS813S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.ABIMEmojiOrderSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes29.dex */
public final class EmoticonIndicator {
    public final View LIZ;
    public final EmojiChooseParams LIZIZ;
    public final EmoticonPanelVM LIZJ;
    public final CoroutineScope LIZLLL;
    public final Context LJ;
    public final View LJFF;
    public final RecyclerView LJI;
    public final RemoteImageView LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public int LJIIJJI;

    public final C1741230vIs LIZLLL() {
        return (C1741230vIs) this.LJIIIIZZ.getValue();
    }

    public final List<InterfaceC1741420vJB> LIZIZ(List<? extends AbsEmoticonPage<?>> list) {
        ArrayList arrayList = new ArrayList();
        if (this.LIZJ.LIZIZ()) {
            arrayList.add(new GifSearchIndicator(this.LIZIZ, this.LIZJ.LIZJ));
        }
        arrayList.addAll(list);
        return arrayList;
    }

    public final List<InterfaceC1741420vJB> LIZJ(List<? extends AbsEmoticonPage<?>> list) {
        ArrayList arrayList = new ArrayList();
        if (this.LIZJ.LIZIZ()) {
            C034K c034k = ABIMEmojiOrderSetting.LIZ;
            if (ABIMEmojiOrderSetting.LIZJ(2, this.LIZIZ.getCallerType())) {
                arrayList.add(new GifSearchIndicator(this.LIZIZ, this.LIZJ.LIZJ));
            }
        }
        if (((Boolean) this.LJIIJ.getValue()).booleanValue()) {
            C034K c034k2 = ABIMEmojiOrderSetting.LIZ;
            if (ABIMEmojiOrderSetting.LIZJ(1, this.LIZIZ.getCallerType())) {
                EmojiChooseParams emojiChooseParams = this.LIZIZ;
                Context context = this.LJ;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                arrayList.add(new C1740340vHR(context, emojiChooseParams));
            }
        }
        arrayList.addAll(list);
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS813S0100000_34(this, 0));
        }
        return arrayList;
    }

    public final void LJ(boolean z) {
        int i;
        RemoteImageView remoteImageView = this.LJII;
        if (remoteImageView != null) {
            if (!z) {
                remoteImageView.setVisibility(8);
                return;
            }
            remoteImageView.setVisibility(0);
            if (this.LIZIZ.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                i = R.drawable.__res_0x7f081c49;
            } else {
                i = R.drawable.__res_0x7f081c48;
            }
            remoteImageView.setImageResource(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS57S0100000_20(this, 80));
            remoteImageView.setContentDescription(String.valueOf(this.LJ.getString(R.string.__res_0x7f112b15)));
        }
    }

    public final void LJFF(List<? extends AbsEmoticonPage<?>> pageList) {
        int i;
        Intrinsics.checkNotNullParameter(pageList, "pageList");
        if (ABIMEmojiOrderSetting.LIZLLL() && this.LIZIZ.isIMScene()) {
            RemoteImageView remoteImageView = this.LJII;
            if (remoteImageView != null) {
                int iLIZJ = ((C034K) ABIMEmojiOrderSetting.LIZIZ.getValue()).LIZJ();
                if (iLIZJ < 0) {
                    remoteImageView.setVisibility(8);
                } else if (iLIZJ == 1) {
                    LJ(((Boolean) this.LJIIJ.getValue()).booleanValue());
                } else if (iLIZJ == 2) {
                    RemoteImageView remoteImageView2 = this.LJII;
                    if (remoteImageView2 != null) {
                        if (!this.LIZJ.LIZIZ()) {
                            remoteImageView2.setVisibility(8);
                        } else {
                            remoteImageView2.setVisibility(0);
                            if (this.LIZIZ.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                                i = R.drawable.__res_0x7f081c1d;
                            } else {
                                i = R.drawable.__res_0x7f081c1e;
                            }
                            remoteImageView2.setImageResource(i);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView2, new ACListenerS57S0100000_20(this, 81));
                            remoteImageView2.setContentDescription(String.valueOf(this.LJ.getString(R.string.__res_0x7f112b02)));
                        }
                    }
                } else {
                    remoteImageView.setVisibility(8);
                }
            }
            LIZLLL().setData(LIZJ(pageList));
        } else {
            LJ(((Boolean) this.LJIIJ.getValue()).booleanValue());
            LIZLLL().setData(LIZIZ(pageList));
        }
        RecyclerView recyclerView = this.LJI;
        if (recyclerView.getItemAnimator() instanceof SimpleItemAnimator) {
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) this.LJIIIZ.getValue());
        recyclerView.setAdapter(LIZLLL());
        C0MDK.LIZIZ(FlowKt.onEach(this.LIZJ.LJIIJJI, new EmoticonIndicator$setup$2(this, null)), this.LIZLLL);
        FlowKt.launchIn(FlowKt.onEach(this.LIZJ.LJIILIIL, new EmoticonIndicator$setup$3(this, null)), this.LIZLLL);
        FlowKt.launchIn(FlowKt.onEach(this.LIZJ.LJIIIZ, new EmoticonIndicator$setup$4(this, null)), this.LIZLLL);
    }

    public final void LIZ(int i, boolean z) {
        int iFindFirstCompletelyVisibleItemPosition = ((LinearLayoutManager) this.LJIIIZ.getValue()).findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = ((LinearLayoutManager) this.LJIIIZ.getValue()).findLastCompletelyVisibleItemPosition();
        if (i < iFindFirstCompletelyVisibleItemPosition || i > iFindLastCompletelyVisibleItemPosition) {
            EmojiChooseParams emojiChooseParams = this.LIZIZ;
            if (emojiChooseParams.enableShopEmoji && (i == 1 || (i == 2 && emojiChooseParams.enableShowSearchTab))) {
                this.LJI.smoothScrollToPosition(0);
            } else if (z) {
                this.LJI.scrollToPosition(i);
            } else {
                this.LJI.smoothScrollToPosition(i);
            }
        }
    }

    public EmoticonIndicator(View parentView, EmojiChooseParams params, EmoticonPanelVM panelViewModel, CoroutineScope panelScope) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(panelViewModel, "panelViewModel");
        Intrinsics.checkNotNullParameter(panelScope, "panelScope");
        this.LIZ = parentView;
        this.LIZIZ = params;
        this.LIZJ = panelViewModel;
        this.LIZLLL = panelScope;
        this.LJ = parentView.getContext();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.hmm);
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.hmn);
        this.LJI = recyclerView;
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.x8x);
        this.LJII = remoteImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.hl8);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 9));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 11));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 10));
        this.LJIIJJI = -1;
        if (!params.isEnableEmojiTabLayout) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (ImShareInputEmoticonExp.LIZ() && recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(false);
        }
        if (params.isLandscape && remoteImageView != null) {
            ViewGroup.LayoutParams layoutParams = remoteImageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(UnitUtils.dp2px(32.0d));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, marginLayoutParams);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.ztx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(params.indicatorDivider ? 0 : 8);
        }
    }
}

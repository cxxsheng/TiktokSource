package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.xmoji;

import X.AbstractC1740950vIQ;
import X.C1739750vGU;
import X.C1739790vGY;
import X.C1739970vGq;
import X.C1740240vHH;
import X.C1740500vHh;
import X.C1740870vII;
import X.C1741720vJf;
import X.C1741940vK1;
import X.InterfaceC1740400vHX;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.IMEnableEmojiPanelUp;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class XEmojiEmoticonPage extends AbsEmoticonPage<XEmojiPageVM> {
    public FrameLayout LJJ;
    public final Lazy LJJI;

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIL() {
        return R.layout.__res_0x7f0d0f8a;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIZILJ() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // X.InterfaceC1741420vJB
    public final int getSortType() {
        return 11;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LJJI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJ() {
        AbstractC1740950vIQ abstractC1740950vIQ = this.LIZIZ.LIZIZ;
        if ((abstractC1740950vIQ instanceof C1740870vII) && abstractC1740950vIQ != null) {
            abstractC1740950vIQ.LJI(C1741940vK1.LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final InterfaceC1740400vHX LJIIIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final EmojiChooseParams emojiChooseParams = this.LIZJ;
        final XEmojiPageVM xEmojiPageVM = (XEmojiPageVM) this.LIZIZ;
        return new C1739790vGY(context, emojiChooseParams, xEmojiPageVM) { // from class: X.0vGN
            @Override // X.C1739790vGY
            public final int LLLLZLLIL() {
                EmojiChooseParams emojiChooseParams2 = this.y;
                if (!emojiChooseParams2.isCommentChoosePanel && emojiChooseParams2.getCallerType() != 0) {
                    return super.LLLLZLLIL();
                }
                return (int) UIUtils.dip2Px(this.x, 80.0f);
            }

            @Override // X.C1739790vGY
            public final C2259681DPv LLLZ(boolean z) {
                int iDip2Px = 0;
                if (this.y.getCallerType() == 0) {
                    if (!IMEnableEmojiPanelUp.LIZ()) {
                        iDip2Px = (int) UIUtils.dip2Px(this.x, 20.0f);
                    }
                    return new C2259681DPv(0, iDip2Px, (int) UIUtils.dip2Px(this.x, 12.0f), -1, 0, 0, 0, 0, false, 448);
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
            public final void setData(List<BaseEmoji> list) {
                BaseEmoji baseEmoji;
                if (this.y.getCallerType() == 0 && list != null && (!list.isEmpty()) && ((baseEmoji = (BaseEmoji) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || baseEmoji.LJIIJ != 7)) {
                    BaseEmoji baseEmoji2 = new BaseEmoji();
                    baseEmoji2.LJIIJ = 7;
                    list.add(0, baseEmoji2);
                }
                super.setData(list);
            }

            @Override // X.C1739790vGY
            public final int LLLLZLLLI(int i, int i2) {
                int itemViewType = getItemViewType(i);
                if (itemViewType != 6 && itemViewType != 7) {
                    return 1;
                }
                return i2;
            }

            @Override // X.C1739790vGY
            public final void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
                Collection collection = this.mItems;
                if (collection != null && !collection.isEmpty() && viewHolder != null) {
                    if (viewHolder instanceof C1739670vGM) {
                        C1739670vGM c1739670vGM = (C1739670vGM) viewHolder;
                        c1739670vGM.reset();
                        String string = this.x.getString(R.string.__res_0x7f11b990);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c1739670vGM.h2(string);
                        ViewOnClickListenerC2167008Uf viewOnClickListenerC2167008Uf = new View.OnClickListener() { // from class: X.08Uf
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ViewEventTracker.onViewClick(view);
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, ViewOnClickListenerC2167008Uf.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(ViewOnClickListenerC2167008Uf viewOnClickListenerC2167008Uf2, View view) {
                                viewOnClickListenerC2167008Uf2.getClass();
                                Activity topActivity = ActivityStack.getTopActivity();
                                String simpleName = null;
                                if (topActivity != null) {
                                    PlatformAbility.LIZIZ.getEmoji().LIZLLL(topActivity, "click_tab_button", true, null);
                                }
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(viewOnClickListenerC2167008Uf2.toString());
                                        sb.append(',');
                                        if (view != null) {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.xmoji.XEmojiPageAdapter$getOnTitleCLickListener$1", "com_ss_android_ugc_aweme_emoji_emoticonpanel_page_xmoji_XEmojiPageAdapter$getOnTitleCLickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        };
                        String string2 = this.x.getString(R.string.__res_0x7f11b991);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        DmtTextView dmtTextView = c1739670vGM.d;
                        if (dmtTextView != null) {
                            dmtTextView.setVisibility(0);
                            c1739670vGM.d.setText(string2);
                            DmtTextView dmtTextView2 = c1739670vGM.d;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(string2);
                            sb.append(", ");
                            sb.append(c1739670vGM.a.getString(R.string.__res_0x7f11016b));
                            dmtTextView2.setContentDescription(StringBuilderCache.release(sb));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1739670vGM.d, viewOnClickListenerC2167008Uf);
                        }
                        DmtTextView dmtTextView3 = c1739670vGM.e;
                        if (dmtTextView3 != null) {
                            dmtTextView3.setVisibility(0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1739670vGM.e, viewOnClickListenerC2167008Uf);
                            return;
                        }
                        return;
                    }
                    super.LLLZL(i, viewHolder);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, emojiChooseParams, xEmojiPageVM);
                Intrinsics.checkNotNullParameter(context, "ctx");
                Intrinsics.checkNotNullParameter(emojiChooseParams, "params");
                Intrinsics.checkNotNullParameter(xEmojiPageVM, "pageVM");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIIJ(String source) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(this.LIZIZ.LJFF.getValue().LIZ, C1740500vHh.LIZ)) {
            String strLJIILIIL = LJIILIIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("renderEmpty() called with: source = ");
            sb.append(source);
            IMLog.i(strLJIILIIL, StringBuilderCache.release(sb));
            FrameLayout frameLayout = this.LJJ;
            if (frameLayout != null) {
                EmojiExtParams emojiExtParams = this.LIZJ.extParams;
                if (emojiExtParams != null) {
                    emojiExtParams.getConvId();
                }
                if (this.LIZJ.getCallerType() == 0) {
                    str = "im_input";
                } else if (1 == this.LIZJ.getCallerType()) {
                    str = UGCMonitor.EVENT_COMMENT;
                } else {
                    str = "";
                }
                View viewLIZIZ = new C1739750vGU(str, frameLayout, this.LIZJ, (XEmojiPageVM) this.LIZIZ).LIZIZ(frameLayout, this.LIZJ.lightDarkMode);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                frameLayout.addView(viewLIZIZ);
                frameLayout.setVisibility(0);
                View view = this.LJIIJJI;
                if (view != null) {
                    ViewExtensionKt.LJFF(view);
                }
                C1740240vHH c1740240vHH = this.LJFF;
                if (c1740240vHH != null) {
                    c1740240vHH.LIZ();
                    return;
                }
                return;
            }
            return;
        }
        super.LJJIIJ(source);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XEmojiEmoticonPage(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, new XEmojiPageVM(panelVM, abstractC1740950vIQ));
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 25));
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJIJJ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJJ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yzz);
        super.LJIJJ(view, z);
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIII(String source, C1739970vGq uiState) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        FrameLayout frameLayout = this.LJJ;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            frameLayout.setVisibility(8);
        }
        LJIJ(true, true);
        InterfaceC1740400vHX interfaceC1740400vHX = this.LJII;
        if (interfaceC1740400vHX != null) {
            interfaceC1740400vHX.LLIIJI(uiState.LIZIZ, true);
            RecyclerView recyclerView = this.LJI;
            Intrinsics.checkNotNull(recyclerView);
            interfaceC1740400vHX.LLILZ(recyclerView, false, false, LJIILL());
        }
    }
}

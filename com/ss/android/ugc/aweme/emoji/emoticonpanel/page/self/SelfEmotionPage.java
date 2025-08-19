package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self;

import X.AbstractC1740450vHc;
import X.AbstractC1740950vIQ;
import X.C1474605jB;
import X.C1739000vFH;
import X.C1739040vFL;
import X.C1739780vGX;
import X.C1739970vGq;
import X.C1740240vHH;
import X.C1740470vHe;
import X.C1740500vHh;
import X.C1740520vHj;
import X.C1740530vHk;
import X.C1740710vI2;
import X.C1741720vJf;
import X.C1745020vOz;
import X.InterfaceC1740400vHX;
import Y.ACListenerS33S0300000_34;
import Y.ASListenerS23S0100000_34;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiAddRecommendModuleExp;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SelfEmotionPage extends AbsEmoticonPage<SelfPageVM> {
    public ViewGroup LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public final Lazy LJJII;
    public final int LJJIII;

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage, com.ss.android.ugc.aweme.emoji.base.IEmojiType
    public final int LIZIZ() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIL() {
        return R.layout.__res_0x7f0d0f8a;
    }

    @Override // X.InterfaceC1741420vJB
    public final int getSortType() {
        return 6;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIZILJ() {
        return this.LJJIII;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LJJII.getValue();
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIFFI() {
        super.LJJIFFI();
        if (this.LIZ.LJIILJJIL.getValue().booleanValue() && SelfEmojiDataRepository.b == 1 && SelfEmojiDataRepository.f9692m.isEmpty()) {
            C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f112ade, 0, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final InterfaceC1740400vHX LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1739780vGX(context, this.LIZJ, (SelfPageVM) this.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJIJI(View view) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJIJI(view);
        if (SelfEmojiAddRecommendModuleExp.LIZ() && (recyclerView = this.LJI) != null) {
            recyclerView.addOnScrollListener(new ASListenerS23S0100000_34(this, 0));
        }
    }

    public final void LJJIJIIJI(String str) {
        RecyclerView.Adapter adapter;
        C1739780vGX c1739780vGX;
        String enterFrom;
        String chatType;
        long jLongValue;
        Long toUserId;
        RecyclerView recyclerView = this.LJI;
        String convId = null;
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if ((adapter instanceof C1739780vGX) && (c1739780vGX = (C1739780vGX) adapter) != null && c1739780vGX.F) {
            if (this.LIZJ.isIMScene()) {
                if (this.LIZJ.isIMHalfScreen) {
                    enterFrom = "chat_half";
                } else {
                    enterFrom = "chat";
                }
            } else if (this.LIZJ.isCommentScene()) {
                enterFrom = UGCMonitor.EVENT_COMMENT;
            } else {
                EmojiExtParams emojiExtParams = this.LIZJ.extParams;
                if (emojiExtParams != null) {
                    enterFrom = emojiExtParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
            }
            C1739040vFL c1739040vFL = new C1739040vFL();
            c1739040vFL.LIZ.LIZ = enterFrom;
            EmojiExtParams emojiExtParams2 = this.LIZJ.extParams;
            if (emojiExtParams2 != null) {
                chatType = emojiExtParams2.getChatType();
            } else {
                chatType = null;
            }
            c1739040vFL.LIZ.LJIIJ = chatType;
            EmojiExtParams emojiExtParams3 = this.LIZJ.extParams;
            if (emojiExtParams3 != null) {
                convId = emojiExtParams3.getConvId();
            }
            c1739040vFL.LIZ.LJIIIIZZ = convId;
            EmojiExtParams emojiExtParams4 = this.LIZJ.extParams;
            if (emojiExtParams4 != null && (toUserId = emojiExtParams4.getToUserId()) != null) {
                jLongValue = toUserId.longValue();
            } else {
                jLongValue = 0;
            }
            C1739000vFH c1739000vFH = c1739040vFL.LIZ;
            c1739000vFH.LJIIJJI = jLongValue;
            c1739000vFH.LJJIIJZLJL.put("action_type", str);
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            EmojiBusinessMobHelper.LJIIL(c1739000vFH);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIIJ(String source) throws Throwable {
        Intrinsics.checkNotNullParameter(source, "source");
        C1739970vGq value = this.LIZIZ.LJFF.getValue();
        AbstractC1740450vHc abstractC1740450vHc = value.LIZ;
        if (Intrinsics.areEqual(abstractC1740450vHc, C1740500vHh.LIZ)) {
            String strLJIILIIL = LJIILIIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("renderErrorUI() called with: source = ");
            sb.append(source);
            IMLog.i(strLJIILIIL, StringBuilderCache.release(sb));
            ViewGroup viewGroup = this.LJJ;
            if (viewGroup != null) {
                EmojiChooseParams emojiChooseParams = this.LIZJ;
                C1740470vHe c1740470vHe = new C1740470vHe(emojiChooseParams);
                Boolean boolValueOf = Boolean.valueOf(emojiChooseParams.lightDarkMode);
                Context context = viewGroup.getContext();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0f80, viewGroup, false);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hlg)).setImageResource(R.drawable.__res_0x7f081c00);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._44_res_0x7f0a052f), new ACListenerS33S0300000_34(c1740470vHe, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, context, 0));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(context.getString(R.string.__res_0x7f112aaf));
                sb2.append(", 按钮");
                C1474605jB.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, StringBuilderCache.release(sb2));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hlg);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hlh);
                    if (boolValueOf.booleanValue() && TiktokSkinHelper.isNightMode()) {
                        if (imageView != null) {
                            imageView.setImageDrawable(imageView.getResources().getDrawable(R.drawable.__res_0x7f081c01));
                        }
                        if (textView != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060096));
                        }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                viewGroup.setVisibility(0);
            }
            LJIJ(false, false);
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
        if (abstractC1740450vHc instanceof C1740530vHk) {
            LJJIII(source, value);
            LJIJ(true, true);
            ViewGroup viewGroup2 = this.LJJ;
            if (viewGroup2 == null || viewGroup2.getVisibility() == 8) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            viewGroup2.setVisibility(8);
            return;
        }
        if (abstractC1740450vHc instanceof C1740520vHj) {
            LJJIIZI(true, true);
            ViewGroup viewGroup3 = this.LJJ;
            if (viewGroup3 == null || viewGroup3.getVisibility() == 8) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
            viewGroup3.setVisibility(8);
            return;
        }
        super.LJJIIJ(source);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfEmotionPage(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, new SelfPageVM(panelVM, abstractC1740950vIQ));
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 20));
        this.LJJIII = 15;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJIJJ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yzz);
        super.LJIJJ(view, z);
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIII(String source, C1739970vGq uiState) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        InterfaceC1740400vHX interfaceC1740400vHX = this.LJII;
        if (interfaceC1740400vHX != null) {
            interfaceC1740400vHX.LLIIJI(uiState.LIZIZ, true);
            RecyclerView recyclerView = this.LJI;
            Intrinsics.checkNotNull(recyclerView);
            interfaceC1740400vHX.LLILZ(recyclerView, false, false, LJIILL());
        }
    }
}

package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small;

import X.AbstractC1740950vIQ;
import X.C1739830vGc;
import X.C1739850vGe;
import X.C1739970vGq;
import X.C1740240vHH;
import X.C1741720vJf;
import X.InterfaceC1740400vHX;
import android.content.Context;
import android.util.TypedValue;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.util.EmojiLargeFontUtils;
import com.ss.android.ugc.aweme.emoji.smallemoji.RecentSmallEmojiRepo;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes29.dex */
public final class SmallEmotionPage extends AbsEmoticonPage<SmallPageVM> {
    public boolean LJJ;
    public Boolean LJJI;
    public final Lazy LJJIFFI;
    public final int LJJII;

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIJJI() {
        return R.layout.__res_0x7f0d0f7a;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIL() {
        return R.layout.__res_0x7f0d0f89;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIILLIIL() {
        return 60;
    }

    @Override // X.InterfaceC1741420vJB
    public final int getSortType() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIZILJ() {
        return this.LJJII;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LJJIFFI.getValue();
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIFFI() {
        super.LJJIFFI();
        if (this.LJJ) {
            LJJIIJ("tryDelayRender");
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJIJJLI() {
        if (this.LJIILIIL != null) {
            return;
        }
        this.LJIILIIL = FlowKt.launchIn(FlowKt.onEach(FlowKt.drop(this.LIZIZ.LJFF, 1), new SmallEmotionPage$observeUIState$1(this, null)), this.LIZLLL);
        FlowKt.launchIn(FlowKt.onEach(FlowKt.drop(this.LIZ.LJIILJJIL, 1), new SmallEmotionPage$observeUIState$2(this, null)), this.LIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJIL() {
        InterfaceC1740400vHX interfaceC1740400vHX;
        C1739850vGe c1739850vGeLJJIJ = LJJIJ(this.LIZ.LJIJJ);
        Intrinsics.checkNotNullParameter(c1739850vGeLJJIJ, "<set-?>");
        this.LJIIIZ = c1739850vGeLJJIJ;
        C1740240vHH c1740240vHH = this.LJFF;
        if (c1740240vHH != null) {
            C1739850vGe pageViewParams = LJIILL();
            Intrinsics.checkNotNullParameter(pageViewParams, "pageViewParams");
            c1740240vHH.LIZJ = pageViewParams;
            c1740240vHH.LIZIZ();
        }
        RecyclerView recyclerView = this.LJI;
        if (recyclerView != null && (interfaceC1740400vHX = this.LJII) != null) {
            interfaceC1740400vHX.LLILZ(recyclerView, ((SmallPageVM) this.LIZIZ).LJIILIIL, true, LJIILL());
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        super.LJJIIJ(source);
        this.LJJ = false;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final InterfaceC1740400vHX LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1739830vGc(context, this.LIZJ, (SmallPageVM) this.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final C1739850vGe LJJIJ(int i) {
        int iLIZJ;
        boolean z;
        int iLJI;
        int iRoundToInt;
        float fFloatValue;
        float f;
        int i2 = i;
        EmoticonPanelVM emoticonPanelVM = this.LIZ;
        EmojiChooseParams emojiChooseParams = emoticonPanelVM.LIZIZ;
        if (!emojiChooseParams.isPadMode || (iLIZJ = emojiChooseParams.screenWidthInject) <= 0) {
            iLIZJ = emoticonPanelVM.LIZJ();
        }
        if (i2 <= 0) {
            i2 = this.LIZ.LJIJJ;
        }
        boolean z2 = this.LIZJ.isLandscape;
        Lazy lazy = EmojiLargeFontUtils.LIZ;
        boolean z3 = false;
        if (((Number) lazy.getValue()).floatValue() > 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fFloatValue = ((Number) lazy.getValue()).floatValue();
            iRoundToInt = MathKt__MathJVMKt.roundToInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fFloatValue);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(z2);
            sb.append(", injectPhoneWidth=");
            sb.append(iLIZJ);
            sb.append(", rvWidth=");
            sb.append(i2);
            sb.append(",fontScale=");
            sb.append(fFloatValue);
            CrashlyticsWrapper.log(4, "PageViewParams-getSysSmallColumnNum", StringBuilderCache.release(sb));
            if (z2) {
                iLJI = 12;
            } else {
                float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fFloatValue;
                float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fFloatValue;
                float fApplyDimension = TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                Context applicationContext = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
                EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
                int iLJFF = EmojiColumnsHelper.LJFF(iLIZJ, i2, applicationContext);
                float f2 = fRoundToInt + fApplyDimension;
                if (f2 == 0.0f) {
                    z3 = true;
                }
                if (z3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("minWidth is 0, screenWidth = ");
                    sb2.append(iLJFF);
                    sb2.append(" marginLeftOrRightPx = ");
                    sb2.append(fRoundToInt2);
                    sb2.append("  minSpacePx = ");
                    sb2.append(fApplyDimension);
                    sb2.append(" itemWidthPx = ");
                    sb2.append(fRoundToInt);
                    sb2.append(" minWidth = ");
                    sb2.append(f2);
                    sb2.append(' ');
                    CrashlyticsWrapper.log(6, "PageViewParams-getColumnsCount", StringBuilderCache.release(sb2));
                }
                if (f2 > 0.0f) {
                    iLJI = (int) Math.floor(((iLJFF - (fRoundToInt2 * 2.0d)) + fApplyDimension) / f2);
                } else {
                    iLJI = -1;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("screenWidth = ");
                sb3.append(iLJFF);
                sb3.append(" marginLeftOrRightPx = ");
                sb3.append(fRoundToInt2);
                sb3.append("  minSpacePx = ");
                sb3.append(fApplyDimension);
                sb3.append(" itemWidthPx = ");
                sb3.append(fRoundToInt);
                sb3.append(" minWidth = ");
                sb3.append(f2);
                sb3.append(" ,result=");
                sb3.append(iLJI);
                CrashlyticsWrapper.log(4, "EmojiColumnsHelper", StringBuilderCache.release(sb3));
                if (iLJI == -1) {
                    CrashlyticsWrapper.log(4, "PageViewParams-getSysSmallColumnNumInPortrait", "columnsCount is  -1 ,fallback 7");
                    iLJI = 7;
                }
            }
        } else {
            EmojiColumnsHelper emojiColumnsHelper2 = EmojiColumnsHelper.LIZ;
            iLJI = EmojiColumnsHelper.LJI(iLIZJ, i2, z2);
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 54.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            fFloatValue = 1.0f;
        }
        if (iLJI <= 0) {
            iLJI = 6;
        }
        this.LIZIZ.LIZLLL = iLJI;
        float f3 = 7.0f;
        if (z2) {
            f = 32.0f;
            f3 = 16.0f;
        } else {
            f = 7.0f;
        }
        C1739850vGe c1739850vGe = new C1739850vGe(iLJI, iLIZJ, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), iRoundToInt, i2);
        c1739850vGe.LJI = fFloatValue;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("smallEmoji emojiTypeKey:");
        sb4.append(this.LIZIZ.LIZJ());
        sb4.append(",params= ");
        sb4.append(c1739850vGe);
        IMLog.i(StringBuilderCache.release(sb4));
        return c1739850vGe;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIII(String source, C1739970vGq uiState) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        LJIJ(true, true);
        InterfaceC1740400vHX interfaceC1740400vHX = this.LJII;
        if (interfaceC1740400vHX != null) {
            interfaceC1740400vHX.LLIIJI(uiState.LIZIZ, true);
            boolean z = ((SmallPageVM) this.LIZIZ).LJIILIIL;
            RecyclerView recyclerView = this.LJI;
            Intrinsics.checkNotNull(recyclerView);
            interfaceC1740400vHX.LLILZ(recyclerView, z, true ^ Intrinsics.areEqual(Boolean.valueOf(z), this.LJJI), LJIILL());
            this.LJJI = Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallEmotionPage(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, new SmallPageVM(panelVM, abstractC1740950vIQ));
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        if (this.LIZJ.showLastEmoji) {
            SmallPageVM smallPageVM = (SmallPageVM) this.LIZIZ;
            CoroutineScope pageScope = this.LIZLLL;
            smallPageVM.getClass();
            Intrinsics.checkNotNullParameter(pageScope, "pageScope");
            FlowKt.launchIn(FlowKt.onEach(FlowKt.drop(RecentSmallEmojiRepo.LIZ(), 1), new SmallPageVM$observeRecentData$1(smallPageVM, null)), pageScope);
        }
        if (this.LIZJ.isCommentScene()) {
            SmallPageVM smallPageVM2 = (SmallPageVM) this.LIZIZ;
            CoroutineScope pageScope2 = this.LIZLLL;
            smallPageVM2.getClass();
            Intrinsics.checkNotNullParameter(pageScope2, "pageScope");
            FlowKt.launchIn(FlowKt.onEach(FlowKt.drop(OnlineSmallEmojiResManager.LJIILIIL.LJII, 1), new SmallPageVM$observeOnLineEmojiPreloadState$1(smallPageVM2, null)), pageScope2);
        }
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 23));
        this.LJJII = 10;
    }
}

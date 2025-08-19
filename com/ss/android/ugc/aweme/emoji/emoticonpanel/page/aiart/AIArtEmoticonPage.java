package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.aiart;

import X.AbstractC1740950vIQ;
import X.C1739790vGY;
import X.C1739930vGm;
import X.C1740710vI2;
import X.C1741720vJf;
import X.C1745020vOz;
import X.InterfaceC1740400vHX;
import Y.ACListenerS46S0200000_34;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IEmojiType;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiPanelFirstFrameMobSetting;
import com.ss.android.ugc.aweme.emoji.experiment.IMEnableEmojiPanelUp;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.service.IEmojiService;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIArtEmoticonPage extends AbsEmoticonPage<C1739930vGm> {
    public final Lazy LJJ;

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIJJI() {
        return R.layout.__res_0x7f0d0f71;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIL() {
        return R.layout.__res_0x7f0d0f88;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIZILJ() {
        return 2;
    }

    @Override // X.InterfaceC1741420vJB
    public final int getSortType() {
        return 3;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LJJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final void LJJIFFI() {
        super.LJJIFFI();
        if (this.LIZ.LJIILJJIL.getValue().booleanValue() && AIEmojiModel.LIZLLL == 1 && ((ArrayList) AIEmojiModel.LIZJ).isEmpty()) {
            C1745020vOz.LIZIZ(C1740710vI2.LIZJ(), R.string.__res_0x7f112ab4, 0, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final InterfaceC1740400vHX LJIIIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final EmojiChooseParams emojiChooseParams = this.LIZJ;
        final C1739930vGm c1739930vGm = (C1739930vGm) this.LIZIZ;
        return new C1739790vGY(context, emojiChooseParams, c1739930vGm) { // from class: X.0vGG
            public final int F;

            @Override // X.C1739790vGY
            public final int LLLLZLL() {
                return R.layout.__res_0x7f0d0f71;
            }

            @Override // X.C1739790vGY
            public final C2259681DPv LLLZ(boolean z) {
                return new C2259681DPv(0, this.F, (int) UIUtils.dip2Px(this.x, 12.0f), -1, 0, 0, 0, 0, false, 192);
            }

            @Override // X.C1739790vGY
            public final RecyclerView.ViewHolder LLLZLL(int i, ViewGroup viewGroup) throws Throwable {
                GenericDraweeHierarchy hierarchy;
                int i2;
                if (i == 7) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.x), R.layout.__res_0x7f0d0f7e, viewGroup, false);
                    Context context2 = this.x;
                    EmojiChooseParams emojiChooseParams2 = this.y;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1739670vGM(context2, emojiChooseParams2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                AbstractC1739910vGk abstractC1739910vGk = this.z;
                C1734900v8f c1734900v8f = new C1734900v8f(abstractC1739910vGk.LIZ.LJJI.LIZ(viewGroup, R.layout.__res_0x7f0d0f71, abstractC1739910vGk.LIZJ()), this.y);
                EmojiChooseParams params = this.y;
                Intrinsics.checkNotNullParameter(params, "params");
                RemoteImageView remoteImageView = c1734900v8f.b;
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(0);
                }
                RemoteImageView remoteImageView2 = c1734900v8f.b;
                if (remoteImageView2 != null && (hierarchy = remoteImageView2.getHierarchy()) != null) {
                    if (params.lightDarkMode && TiktokSkinHelper.isNightMode()) {
                        i2 = R.color.__res_0x7f060510;
                    } else {
                        i2 = R.color.__res_0x7f060d25;
                    }
                    hierarchy.setPlaceholderImage(i2);
                }
                return c1734900v8f;
            }

            @Override // X.C1739790vGY
            public final void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
                C1739630vGI c1739630vGI;
                int iLIZIZ;
                String staticType;
                C1746130vQm c1746130vQmUserFrescoImCache;
                String str;
                C1739630vGI c1739630vGI2;
                Collection collection = this.mItems;
                boolean z = false;
                if (collection != null && !collection.isEmpty() && viewHolder != null) {
                    if (viewHolder instanceof C1739670vGM) {
                        C1739670vGM c1739670vGM = (C1739670vGM) viewHolder;
                        c1739670vGM.reset();
                        String string = this.x.getString(R.string.__res_0x7f113b11);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c1739670vGM.h2(string);
                        return;
                    }
                    if (!(viewHolder instanceof C1734900v8f)) {
                        return;
                    }
                    AbstractC1739910vGk baseEmojiType = this.z;
                    C1734900v8f c1734900v8f = (C1734900v8f) viewHolder;
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    BaseEmoji baseEmoji = (BaseEmoji) obj;
                    Intrinsics.checkNotNullParameter(baseEmoji, "baseEmoji");
                    Intrinsics.checkNotNullParameter(baseEmojiType, "baseEmojiType");
                    RemoteImageView remoteImageView = c1734900v8f.b;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    RemoteImageView remoteImageView2 = c1734900v8f.b;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(8);
                    }
                    c1734900v8f.itemView.setVisibility(0);
                    c1734900v8f.e = baseEmoji;
                    c1734900v8f.d = baseEmojiType;
                    DmtTextView dmtTextView = c1734900v8f.c;
                    if (dmtTextView != null) {
                        dmtTextView.setVisibility(0);
                    }
                    DmtTextView dmtTextView2 = c1734900v8f.c;
                    String strLIZJ = null;
                    if (dmtTextView2 != null) {
                        if (!(baseEmoji instanceof C1739630vGI) || (c1739630vGI2 = (C1739630vGI) baseEmoji) == null || (str = c1739630vGI2.LJIILIIL) == null) {
                            str = "";
                        }
                        dmtTextView2.setText(str);
                    }
                    RemoteImageView remoteImageView3 = c1734900v8f.b;
                    if (remoteImageView3 != null) {
                        remoteImageView3.setVisibility(0);
                    }
                    RemoteImageView remoteImageView4 = c1734900v8f.b;
                    if (remoteImageView4 != null) {
                        int i2 = c1734900v8f.f;
                        if ((baseEmoji instanceof C1739630vGI) && (c1739630vGI = (C1739630vGI) baseEmoji) != null) {
                            LoadParams.Builder builder = new LoadParams.Builder(remoteImageView4);
                            String str2 = c1739630vGI.LJIIL;
                            LoadParams loadParams = builder.LIZIZ;
                            loadParams.LIZJ = str2;
                            loadParams.LIZLLL = i2;
                            loadParams.LJ = i2;
                            IIMInternalService.Companion.getClass();
                            IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
                            if (imMainProxy != null && (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) != null && c1746130vQmUserFrescoImCache.LIZ) {
                                z = true;
                            }
                            builder.LIZIZ(z);
                            boolean zLJIIJ = EmojiServiceProxy.get().LJIIJ("emoji_panel");
                            if (zLJIIJ || EmojiPanelFirstFrameMobSetting.LIZ()) {
                                IEmojiService iEmojiService = EmojiServiceProxy.get();
                                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                                IEmojiType iEmojiType = c1734900v8f.d;
                                if (iEmojiType != null) {
                                    iLIZIZ = iEmojiType.LIZIZ();
                                } else {
                                    iLIZIZ = -1;
                                }
                                String strLJFF = EmojiBusinessMobHelper.LJFF(iLIZIZ, baseEmoji, null);
                                Boolean bool = Boolean.FALSE;
                                Emoji detailEmoji = baseEmoji.getDetailEmoji();
                                if (detailEmoji != null) {
                                    staticType = detailEmoji.getStaticType();
                                } else {
                                    staticType = null;
                                }
                                IEmojiType iEmojiType2 = c1734900v8f.d;
                                if (iEmojiType2 != null) {
                                    strLIZJ = iEmojiType2.LIZJ();
                                }
                                builder.LIZIZ.LJIIL = iEmojiService.LJFF(new C1752590vbC("emoji_panel", strLJFF, bool, staticType, false, null, zLJIIJ, strLIZJ, null, 624));
                            }
                            C1883590z0U.LIZIZ(builder.LIZ());
                        }
                    }
                    View view = c1734900v8f.itemView;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(baseEmoji.getText());
                    sb.append(", ");
                    sb.append(c1734900v8f.itemView.getContext().getString(R.string.__res_0x7f11016b));
                    view.setContentDescription(StringBuilderCache.release(sb));
                    AFLambdaS392S0000000_34 clickCallback = AFLambdaS392S0000000_34.get$arr$(5);
                    Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1734900v8f.itemView, new ACListenerS46S0200000_34(c1734900v8f, clickCallback, 0));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                int iDip2Px;
                super(context, emojiChooseParams, c1739930vGm);
                Intrinsics.checkNotNullParameter(context, "ctx");
                Intrinsics.checkNotNullParameter(emojiChooseParams, "params");
                Intrinsics.checkNotNullParameter(c1739930vGm, "pageVM");
                if (IMEnableEmojiPanelUp.LIZ()) {
                    iDip2Px = 0;
                } else {
                    iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
                }
                this.F = iDip2Px;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIArtEmoticonPage(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, new C1739930vGm(panelVM, abstractC1740950vIQ));
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 13));
    }
}

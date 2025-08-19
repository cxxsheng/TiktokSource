package com.ss.android.ugc.aweme.emoji.emoticonpanel.page.interactive;

import X.AbstractC1740950vIQ;
import X.C1739790vGY;
import X.C1739850vGe;
import X.C1739920vGl;
import X.C1740070vH0;
import X.C1741720vJf;
import X.InterfaceC1740400vHX;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.bean.AnimateIcon;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM;
import com.ss.android.ugc.aweme.emoji.experiment.InteractiveTabGuideSetting;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InteractiveEmoticonPage extends AbsEmoticonPage<C1740070vH0> {
    public final Lazy LJJ;
    public final int LJJI;

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIL() {
        return R.layout.__res_0x7f0d0f88;
    }

    @Override // X.InterfaceC1741420vJB
    public final int getSortType() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final int LJIIZILJ() {
        return this.LJJI;
    }

    @Override // X.InterfaceC1741420vJB
    public final C1741720vJf LJI() {
        return (C1741720vJf) this.LJJ.getValue();
    }

    public final AnimateIcon LJJIJIIJI() {
        AnimateIcon animateIcon;
        if (!((Boolean) InteractiveTabGuideSetting.LIZ.getValue()).booleanValue()) {
            IMLog.i("InteractiveEmoticonPage", "enableInteractTabAnim != 1");
            return null;
        }
        Resources resources = ((C1740070vH0) this.LIZIZ).LJIIL;
        if (resources != null && (animateIcon = resources.getAnimateIcon()) != null) {
            long jLJIILL = IMInternalProxy.get().getUtilService().LJIILL();
            if (jLJIILL >= animateIcon.getStartTime() && jLJIILL <= animateIcon.getEndTime()) {
                C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
                String name = animateIcon.getName();
                if (name == null) {
                    name = "";
                }
                SharedPreferences sharedPreferences = c1739920vGlLIZ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interactive_tab_guide_showed");
                sb.append(name);
                if (sharedPreferences.getBoolean(StringBuilderCache.release(sb), false)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("has show guide: ");
                    sb2.append(animateIcon.getName());
                    IMLog.i("InteractiveEmoticonPage", StringBuilderCache.release(sb2));
                    return null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("return animateIcon: ");
                sb3.append(animateIcon.getName());
                IMLog.i("InteractiveEmoticonPage", StringBuilderCache.release(sb3));
                return animateIcon;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(jLJIILL);
            sb4.append(" not in (");
            sb4.append(animateIcon.getStartTime());
            sb4.append(", ");
            sb4.append(animateIcon.getEndTime());
            sb4.append(')');
            IMLog.i("InteractiveEmoticonPage", StringBuilderCache.release(sb4));
            return null;
        }
        IMLog.i("InteractiveEmoticonPage", "animateIcon is null");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final InterfaceC1740400vHX LJIIIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final EmojiChooseParams emojiChooseParams = this.LIZJ;
        final C1740070vH0 c1740070vH0 = (C1740070vH0) this.LIZIZ;
        return new C1739790vGY(context, emojiChooseParams, c1740070vH0) { // from class: X.0vGT
            @Override // X.C1739790vGY
            public final boolean LLLZLZ() {
                return true;
            }

            @Override // X.C1739790vGY
            public final int LLLLZLLIL() {
                EmojiChooseParams emojiChooseParams2 = this.y;
                if (!emojiChooseParams2.isCommentChoosePanel && emojiChooseParams2.getCallerType() != 0) {
                    return super.LLLLZLLIL();
                }
                return (int) UIUtils.dip2Px(this.x, 80.0f);
            }

            @Override // X.C1739790vGY
            public final void LLLZL(int i, RecyclerView.ViewHolder viewHolder) {
                Collection collection = this.mItems;
                if (collection != null && !collection.isEmpty() && viewHolder != null) {
                    if (viewHolder instanceof C1739670vGM) {
                        C1739670vGM c1739670vGM = (C1739670vGM) viewHolder;
                        c1739670vGM.reset();
                        String string = this.x.getString(R.string.__res_0x7f112ae3);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        c1739670vGM.h2(string);
                        return;
                    }
                    super.LLLZL(i, viewHolder);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, emojiChooseParams, c1740070vH0);
                Intrinsics.checkNotNullParameter(context, "ctx");
                Intrinsics.checkNotNullParameter(emojiChooseParams, "params");
                Intrinsics.checkNotNullParameter(c1740070vH0, "pageVM");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage
    public final C1739850vGe LJJIJ(int i) {
        int i2;
        C1739850vGe c1739850vGeLJJIJ = super.LJJIJ(i);
        EmojiChooseParams emojiChooseParams = this.LIZ.LIZIZ;
        if (!emojiChooseParams.isPadMode || (i2 = emojiChooseParams.screenWidthInject) <= 0) {
            i2 = c1739850vGeLJJIJ.LIZIZ;
        }
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        int iLJ = EmojiColumnsHelper.LJ(i2, c1739850vGeLJJIJ.LJFF);
        c1739850vGeLJJIJ.LIZ = iLJ;
        if (iLJ <= 0) {
            c1739850vGeLJJIJ.LIZ = 4;
        }
        this.LIZIZ.LIZLLL = c1739850vGeLJJIJ.LIZ;
        return c1739850vGeLJJIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractiveEmoticonPage(EmoticonPanelVM panelVM, AbstractC1740950vIQ abstractC1740950vIQ) {
        super(panelVM, new C1740070vH0(panelVM, abstractC1740950vIQ));
        Intrinsics.checkNotNullParameter(panelVM, "panelVM");
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 19));
        this.LJJI = 3;
    }
}

package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import X.C1362860lSb;
import X.C1740710vI2;
import X.C1865690yXc;
import X.C579270Mh0;
import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ABImAwemeReplyEmojiExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.awemereplay.AwemeReplyEmojiListViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ReplyEmojiCellUI extends StubCellUI<ReplyEmojiState> {
    public Drawable newBackground;
    public final List<RemoteImageView> emojiViewList = new ArrayList();
    public final List<TextView> textList = new ArrayList();
    public final List<ViewGroup> emojiLayoutList = new ArrayList();
    public final Lazy enableFeedCardEmojiAll$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(378));
    public final Lazy enableAdjustEmojiSize$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(377));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1682;
    }

    private final boolean getEnableAdjustEmojiSize() {
        return ((Boolean) this.enableAdjustEmojiSize$delegate.getValue()).booleanValue();
    }

    private final boolean getEnableFeedCardEmojiAll() {
        return ((Boolean) this.enableFeedCardEmojiAll$delegate.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        if (C579270Mh0.LIZ()) {
            return R.id.v14;
        }
        return R.id.v11;
    }

    private final int getEmojiPanelHeight() {
        float fDip2Px;
        int iLJ = ABImAwemeReplyEmojiExp.LIZ().LJ();
        if (iLJ != 0) {
            if (iLJ != 1) {
                if (iLJ != 2) {
                    Context context = getItemView().getContext();
                    if (context == null) {
                        context = C1740710vI2.LIZJ();
                    }
                    fDip2Px = UIUtils.dip2Px(context, 54.0f);
                } else {
                    Context context2 = getItemView().getContext();
                    if (context2 == null) {
                        context2 = C1740710vI2.LIZJ();
                    }
                    fDip2Px = UIUtils.dip2Px(context2, 32.0f);
                }
            } else {
                Context context3 = getItemView().getContext();
                if (context3 == null) {
                    context3 = C1740710vI2.LIZJ();
                }
                fDip2Px = UIUtils.dip2Px(context3, 54.0f);
            }
        } else {
            Context context4 = getItemView().getContext();
            if (context4 == null) {
                context4 = C1740710vI2.LIZJ();
            }
            fDip2Px = UIUtils.dip2Px(context4, 54.0f);
        }
        return (int) fDip2Px;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public void onStubViewCreated() {
        this.emojiViewList.clear();
        this.textList.clear();
        this.emojiLayoutList.clear();
        List<RemoteImageView> list = this.emojiViewList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.iah);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        list.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        List<RemoteImageView> list2 = this.emojiViewList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.iai);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        list2.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        List<RemoteImageView> list3 = this.emojiViewList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.iaj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        list3.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        List<TextView> list4 = this.textList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.iak);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        list4.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        List<TextView> list5 = this.textList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.ial);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        list5.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        List<TextView> list6 = this.textList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.iam);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        list6.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        List<ViewGroup> list7 = this.emojiLayoutList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.ian);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        list7.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        List<ViewGroup> list8 = this.emojiLayoutList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.iao);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        list8.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        List<ViewGroup> list9 = this.emojiLayoutList;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.iap);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        list9.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        if (!getEnableFeedCardEmojiAll()) {
            IMExtKt.setHeight(getMMyView(), getEmojiPanelHeight());
        }
        if (getEnableAdjustEmojiSize()) {
            Lazy<Integer> lazy = AwemeReplyEmojiListViewModel.k;
            List<RemoteImageView> emojiViewList = this.emojiViewList;
            Intrinsics.checkNotNullParameter(emojiViewList, "emojiViewList");
            for (View view : emojiViewList) {
                Lazy<Integer> lazy2 = AwemeReplyEmojiListViewModel.k;
                IMViewExtKt.LJIIJ(lazy2.getValue().intValue(), lazy2.getValue().intValue(), view);
            }
        }
    }

    private final Drawable getNewBackground(boolean z) {
        float f;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (z) {
            return ContextCompat.getDrawable(getMHolderContext().getContext(), R.drawable.im_bg_reply_emoji_list_wallpaper);
        }
        if (!ABIMExperienceOptPart1.LJFF() && !ABIMExperienceOptPart1.LJIILJJIL()) {
            return null;
        }
        Drawable drawable = this.newBackground;
        if (drawable != null) {
            return drawable;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        AhaUtil.Companion.getClass();
        if (ABIMExperienceOptPart1.LJFF()) {
            f = 6.0f;
        } else {
            f = 10.0f;
        }
        gradientDrawable.setCornerRadius(C1865690yXc.LIZ(f));
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ABIMExperienceOptPart1.LJIIIZ();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getMHolderContext().getContext(), R.color.BGInput);
        }
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        return gradientDrawable;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ReplyEmojiState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ReplyEmojiState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyEmojiCell, onBindState -> ");
        sb.append(state);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (state.getShow() && state.getEmojiList().size() == 3) {
            inflate();
            int i2 = 0;
            do {
                EmojiServiceProxy.get().getSmartAdapter().bindBaseEmoji(this.emojiViewList.get(i2), state.getEmojiList().get(i2));
                this.textList.get(i2).setText(state.getEmojiNames().get(i2));
                ViewGroup viewGroup = this.emojiLayoutList.get(i2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS7S0101000_2(i2, state, 32));
                C1362860lSb.LIZIZ(0.75f, viewGroup);
                Drawable newBackground = getNewBackground(state.isWallpaperSet());
                if (newBackground == null) {
                    newBackground = ContextCompat.getDrawable(getMHolderContext().getContext(), R.drawable.im_bg_reply_emoji_list);
                }
                viewGroup.setBackground(newBackground);
                i2++;
            } while (i2 < 3);
            getMMyView().setVisibility(0);
            return;
        }
        getMMyView().setVisibility(8);
    }
}

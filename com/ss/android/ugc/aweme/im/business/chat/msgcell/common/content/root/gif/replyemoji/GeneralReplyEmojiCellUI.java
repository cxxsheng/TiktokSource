package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.replyemoji;

import X.AbstractC1707310uQA;
import X.C05I4;
import X.C1362860lSb;
import X.C1707320uQB;
import X.C1707330uQC;
import X.C1865690yXc;
import X.C555440Ljf;
import Y.ACListenerS1S0201000_2;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GeneralReplyEmojiCellUI extends StubCellUI<GeneralReplyEmojiState> {
    public Drawable newBackground;
    public final List<RemoteImageView> emojiViewList = new ArrayList();
    public final List<TextView> textList = new ArrayList();
    public final List<ViewGroup> emojiLayoutList = new ArrayList();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.v12;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.StubCellUI
    public int getStubLayoutRes() {
        return R.layout.__res_0x7f0d1680;
    }

    private final Drawable getNewBackground() {
        float f;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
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
        this.newBackground = gradientDrawable;
        return gradientDrawable;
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
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((GeneralReplyEmojiState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(GeneralReplyEmojiState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        List<AbstractC1707310uQA> emojiList = state.getEmojiList();
        int size = emojiList.size();
        if (state.getShow()) {
            inflate();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    this.emojiLayoutList.get(i2).setVisibility(8);
                } else {
                    this.emojiLayoutList.get(i2).setVisibility(0);
                    AbstractC1707310uQA abstractC1707310uQA = emojiList.get(i2);
                    if (abstractC1707310uQA instanceof C1707320uQB) {
                        EmojiServiceProxy.get().getSmartAdapter().bindBaseEmoji(this.emojiViewList.get(i2), ((C1707320uQB) abstractC1707310uQA).LIZJ);
                    } else if (abstractC1707310uQA instanceof C1707330uQC) {
                        C555440Ljf c555440Ljf = new C555440Ljf(this.emojiViewList.get(i2));
                        c555440Ljf.LIZ.setUrlModel(((C1707330uQC) abstractC1707310uQA).LIZLLL);
                        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(getMHolderContext().getContext(), R.drawable.im_ic_img_signin_defaultavatar);
                        c555440Ljf.LIZ("cause_GeneralReplyEmojiCellUI");
                        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    }
                    this.textList.get(i2).setText(emojiList.get(i2).LIZ);
                    ViewGroup viewGroup = this.emojiLayoutList.get(i2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS1S0201000_2(i2, state, emojiList, 30));
                    C1362860lSb.LIZIZ(0.75f, viewGroup);
                    Drawable newBackground = getNewBackground();
                    if (newBackground == null) {
                        newBackground = ContextCompat.getDrawable(getMHolderContext().getContext(), R.drawable.im_bg_reply_emoji_list);
                    }
                    viewGroup.setBackground(newBackground);
                }
                i2++;
            } while (i2 < 3);
            getMMyView().setVisibility(0);
            return;
        }
        getMMyView().setVisibility(8);
    }
}

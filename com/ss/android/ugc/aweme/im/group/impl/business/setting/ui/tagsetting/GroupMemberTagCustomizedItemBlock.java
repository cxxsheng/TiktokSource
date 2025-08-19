package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting;

import X.AbstractC1755130vfI;
import X.AbstractC1832210xfc;
import X.C0FQ7;
import Y.ACListenerS21S0200000_8;
import Y.ACListenerS45S0100000_8;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.exp.Config;
import com.ss.android.ugc.aweme.im.group.api.exp.ImGroupMemberTagModuleContentConfigSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagCustomizedItemBlock extends AbstractC1755130vfI<GroupMemberTagSettingSelectItemBlock> {
    public final TagItem v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d18a6;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
        LJJII();
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        LJJIZ();
    }

    public final ImageView LJJIJL() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView LJJIJLIJ() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final DuxTextView LJJIL() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        super.LJIIJJI();
        LJIJJLI("tag_choose", new AbstractC1832210xfc<String>() { // from class: X.0vWB
            {
                super(true);
            }

            @Override // X.AbstractC1832210xfc
            public final void LIZIZ(String str) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupMemberTagSettingItemBlock, CURRENT_TAG_CHOOSE, onValue, data = ");
                sb.append(str);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                this.LIZIZ.LJJIZ();
            }
        });
        LJIJJLI("tag_switch", new AbstractC1832210xfc<Boolean>() { // from class: X.0vWA
            {
                super(true);
            }

            @Override // X.AbstractC1832210xfc
            public final void LIZIZ(Boolean bool) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupMemberTagSettingItemBlock, CURRENT_TAG_SWITCH, onValue, data = ");
                sb.append(bool);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                this.LIZIZ.LJJIZ();
            }
        });
    }

    public final void LJJIZ() {
        TagItem tagItem = this.v;
        String strLJ = LJIILLIIL().LJ("tag_choose");
        if (tagItem == null) {
            DuxTextView duxTextViewLJJIL = LJJIL();
            String tagSettingSelectAddMore = ((Config) ImGroupMemberTagModuleContentConfigSetting.LIZIZ.getValue()).getTagSettingSelectAddMore();
            if (tagSettingSelectAddMore == null) {
                tagSettingSelectAddMore = LJIILJJIL().getContext().getString(R.string.__res_0x7f11416d);
                Intrinsics.checkNotNullExpressionValue(tagSettingSelectAddMore, "getString(...)");
            }
            duxTextViewLJJIL.setText(tagSettingSelectAddMore);
            LJJIJL().setVisibility(8);
            LJJIJLIJ().setImageResource(R.drawable.im_icon_group_member_tag_customized_add);
            LJJIJLIJ().setVisibility(0);
        } else {
            LJJIL().setText(tagItem.getNameWithPrefix());
            LJJIJL().setVisibility(0);
            LJJIJLIJ().setImageResource(R.drawable.im_icon_group_member_tag_setting_select);
            if (Intrinsics.areEqual(tagItem.getTagKey(), strLJ)) {
                LJJIJLIJ().setVisibility(0);
            } else {
                LJJIJLIJ().setVisibility(8);
            }
        }
        if (Intrinsics.areEqual(LJIILLIIL().LIZ("tag_switch"), Boolean.TRUE)) {
            LJIILJJIL().setEnabled(true);
            LJJIJL().setEnabled(true);
            LJJIL().setAlpha(1.0f);
            LJJIJL().setAlpha(1.0f);
            LJJIJLIJ().setAlpha(1.0f);
        } else {
            LJIILJJIL().setEnabled(false);
            LJJIJL().setEnabled(false);
            LJJIL().setAlpha(0.34f);
            LJJIJL().setAlpha(0.34f);
            LJJIJLIJ().setAlpha(0.34f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS21S0200000_8(tagItem, this, 26));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIJL(), new ACListenerS45S0100000_8(this, 47));
    }

    public GroupMemberTagCustomizedItemBlock(TagItem tagItem) {
        super(new C0FQ7(null, null, 0, 63));
        this.v = tagItem;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 805));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 803));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 804));
    }
}

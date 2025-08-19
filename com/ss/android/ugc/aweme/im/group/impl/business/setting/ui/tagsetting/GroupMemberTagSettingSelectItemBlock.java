package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting;

import X.AbstractC1755130vfI;
import X.AbstractC1832210xfc;
import X.C0FQ7;
import X.C1712560uYd;
import Y.ACListenerS45S0100000_8;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bd.im.model.group.tag.TagDisplayStyle;
import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.TagModel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagHelper;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagSettingSelectItemBlock extends AbstractC1755130vfI<GroupMemberTagSettingSelectItemBlock> {
    public final TagItem v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d18a7;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
        LJJII();
    }

    public final GroupMemberTagView LJJIJL() {
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GroupMemberTagView) value;
    }

    public final ImageView LJJIJLIJ() {
        Object value = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        super.LJIIJJI();
        LJIJJLI("tag_choose", new AbstractC1832210xfc<String>() { // from class: X.0vVO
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
        LJIJJLI("tag_switch", new AbstractC1832210xfc<Boolean>() { // from class: X.0vVN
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
                this.LIZIZ.LJJIL();
            }
        });
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(this.v.getNameWithPrefix());
        LJJIZ();
        LJJIL();
    }

    public final void LJJIL() {
        Boolean boolLIZ = LJIILLIIL().LIZ("tag_switch");
        Set<String> set = GroupMemberTagHelper.LIZ;
        boolean zLJ = GroupMemberTagHelper.LJ(this.v);
        if (Intrinsics.areEqual(boolLIZ, Boolean.TRUE) && !zLJ) {
            LJIILJJIL().setEnabled(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILJJIL(), new ACListenerS45S0100000_8(this, 48));
            Object value = this.w.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((DuxTextView) value).setAlpha(1.0f);
            LJJIJLIJ().setAlpha(1.0f);
            return;
        }
        LJIILJJIL().setEnabled(false);
        Object value2 = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((DuxTextView) value2).setAlpha(0.34f);
        LJJIJLIJ().setAlpha(0.34f);
    }

    public final void LJJIZ() {
        String strLJ = LJIILLIIL().LJ("tag_choose");
        Set<String> set = GroupMemberTagHelper.LIZ;
        boolean zLJ = GroupMemberTagHelper.LJ(this.v);
        if (Intrinsics.areEqual(strLJ, this.v.getTagKey())) {
            LJJIJLIJ().setVisibility(0);
        } else {
            LJJIJLIJ().setVisibility(8);
        }
        if (!zLJ) {
            if (this.v.getExtraTag() != null) {
                LJJIJL().setVisibility(0);
                GroupMemberTagView groupMemberTagViewLJJIJL = LJJIJL();
                C1712560uYd c1712560uYd = new C1712560uYd();
                TagModel tagModel = new TagModel();
                TagDisplayStyle extraTag = this.v.getExtraTag();
                Intrinsics.checkNotNull(extraTag);
                tagModel.setTagDisplayStyle(extraTag);
                c1712560uYd.LIZ.LIZ = tagModel;
                c1712560uYd.LIZIZ(GroupMemberTagView.g);
                c1712560uYd.LIZ.LIZJ = false;
                c1712560uYd.LIZ(this.f3733t);
                groupMemberTagViewLJJIJL.LIZ(c1712560uYd.LIZ);
                return;
            }
            LJJIJL().setVisibility(8);
            return;
        }
        LJJIJL().setVisibility(0);
        GroupMemberTagView groupMemberTagViewLJJIJL2 = LJJIJL();
        C1712560uYd c1712560uYd2 = new C1712560uYd();
        TagModel tagModel2 = new TagModel();
        tagModel2.setTagDisplayStyle(GroupMemberTagHelper.LIZJ);
        c1712560uYd2.LIZ.LIZ = tagModel2;
        c1712560uYd2.LIZIZ(GroupMemberTagView.g);
        c1712560uYd2.LIZ.LIZJ = false;
        c1712560uYd2.LIZ(this.f3733t);
        groupMemberTagViewLJJIJL2.LIZ(c1712560uYd2.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagSettingSelectItemBlock(TagItem item) {
        super(new C0FQ7(null, null, 0, 63));
        Intrinsics.checkNotNullParameter(item, "item");
        this.v = item;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 812));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 810));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 811));
    }
}

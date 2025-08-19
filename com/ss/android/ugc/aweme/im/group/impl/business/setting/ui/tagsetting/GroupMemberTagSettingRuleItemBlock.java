package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting;

import X.AbstractC1755130vfI;
import X.C0FQ7;
import X.C1712560uYd;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bd.im.model.group.tag.TagDisplayStyle;
import com.bd.im.model.group.tag.TagLevelItem;
import com.bd.im.model.group.tag.TagModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.tag.GroupMemberTagView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagSettingRuleItemBlock extends AbstractC1755130vfI<GroupMemberTagSettingRuleItemBlock> {
    public final TagLevelItem v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // X.AbstractC1755130vfI
    public final int LJJIJIIJIL() {
        return R.layout.__res_0x7f0d18a4;
    }

    @Override // X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1755130vfI, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        super.LJIIJJI();
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZ() {
        LJJII();
    }

    @Override // X.AbstractC1755130vfI
    public final void LJJIIZI() {
        boolean z;
        Object value = this.w.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(this.v.getRuleTitle());
        String ruleSubtitle = this.v.getRuleSubtitle();
        if (ruleSubtitle != null && ruleSubtitle.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Object value2 = this.x.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            ((View) value2).setVisibility(8);
        } else {
            Object value3 = this.x.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            ((View) value3).setVisibility(0);
            Object value4 = this.x.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((TextView) value4).setText(this.v.getRuleSubtitle());
        }
        TagDisplayStyle tagDisplayStyle = this.v.getTagDisplayStyle();
        if (tagDisplayStyle != null) {
            Object value5 = this.y.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((View) value5).setVisibility(0);
            Object value6 = this.y.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            C1712560uYd c1712560uYd = new C1712560uYd();
            TagModel tagModel = new TagModel();
            tagModel.setTagKey(LJIILLIIL().LJ("tag_choose"));
            tagModel.setLevelKey(this.v.getLevelKey());
            tagModel.setTagDisplayStyle(tagDisplayStyle);
            c1712560uYd.LIZ.LIZ = tagModel;
            c1712560uYd.LIZIZ(GroupMemberTagView.e);
            c1712560uYd.LIZ.LIZJ = false;
            c1712560uYd.LIZ(this.f3733t);
            ((GroupMemberTagView) value6).LIZ(c1712560uYd.LIZ);
            return;
        }
        Object value7 = this.y.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        ((View) value7).setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMemberTagSettingRuleItemBlock(TagLevelItem tagLevelItem) {
        super(new C0FQ7(null, null, 0, 63));
        Intrinsics.checkNotNullParameter(tagLevelItem, "tagLevelItem");
        this.v = tagLevelItem;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 808));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 806));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 807));
    }
}

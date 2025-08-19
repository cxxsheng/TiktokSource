package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting;

import X.AbstractC1832210xfc;
import X.AbstractC1832320xfn;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bd.im.model.group.tag.TagItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.tagsetting.GroupMemberTagSettingRuleTipsBlock;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupMemberTagSettingRuleTipsBlock extends AbstractC1832320xfn<GroupMemberTagSettingRuleTipsBlock> {
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 809));

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void LJIIJJI() {
        LJIJJLI("tag_choose", new AbstractC1832210xfc<String>() { // from class: X.0vVh
            {
                super(true);
            }

            @Override // X.AbstractC1832210xfc
            public final void LIZIZ(String str) {
                String tips;
                String str2 = str;
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_MEMBER_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupMemberTagSettingRuleTipsBlock onValue ");
                sb.append(str2);
                Object obj = null;
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Object obj2 = this.LIZIZ.LJIILLIIL().LIZ.get("tag_items");
                if (obj2 == null || !(obj2 instanceof List)) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((TagItem) next).getTagKey(), str2)) {
                            obj = next;
                            break;
                        }
                    }
                    TagItem tagItem = (TagItem) obj;
                    if (tagItem != null && (tips = tagItem.getTips()) != null) {
                        GroupMemberTagSettingRuleTipsBlock groupMemberTagSettingRuleTipsBlock = this.LIZIZ;
                        ((TextView) groupMemberTagSettingRuleTipsBlock.s.getValue()).setText(tips);
                        groupMemberTagSettingRuleTipsBlock.LJJIIJ(0);
                        return;
                    }
                }
                this.LIZIZ.LJJIIJ(8);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d18a5, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }
}

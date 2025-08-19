package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.render;

import X.C1724400urj;
import android.widget.LinearLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public /* synthetic */ class GroupMemberRemoveCellTagRender$tagMethodList$2$1 extends FunctionReferenceImpl implements Function2<IMMember, LinearLayout, Boolean> {
    public GroupMemberRemoveCellTagRender$tagMethodList$2$1(Object obj) {
        super(2, obj, GroupMemberRemoveCellTagRender.class, "tryAddSubscribeTag", "tryAddSubscribeTag(Lcom/ss/android/ugc/aweme/im/sdk/chat/group/model/IMMember;Landroid/widget/LinearLayout;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(IMMember p0, LinearLayout p1) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        GroupMemberRemoveCellTagRender groupMemberRemoveCellTagRender = (GroupMemberRemoveCellTagRender) this.receiver;
        DmtTextView dmtTextView = (DmtTextView) groupMemberRemoveCellTagRender.LJI.LIZ(p1);
        if (C1724400urj.LJ(dmtTextView, p0)) {
            p1.addView(dmtTextView);
            z = true;
        } else {
            groupMemberRemoveCellTagRender.LJI.LIZIZ(dmtTextView);
            z = false;
        }
        return Boolean.valueOf(z);
    }
}

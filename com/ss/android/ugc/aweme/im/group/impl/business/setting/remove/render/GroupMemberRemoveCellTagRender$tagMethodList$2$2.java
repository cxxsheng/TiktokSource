package com.ss.android.ugc.aweme.im.group.impl.business.setting.remove.render;

import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public /* synthetic */ class GroupMemberRemoveCellTagRender$tagMethodList$2$2 extends FunctionReferenceImpl implements Function2<IMMember, LinearLayout, Boolean> {
    public GroupMemberRemoveCellTagRender$tagMethodList$2$2(Object obj) {
        super(2, obj, GroupMemberRemoveCellTagRender.class, "tryAddActiveStatusTag", "tryAddActiveStatusTag(Lcom/ss/android/ugc/aweme/im/sdk/chat/group/model/IMMember;Landroid/widget/LinearLayout;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(IMMember p0, LinearLayout p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return Boolean.valueOf(((GroupMemberRemoveCellTagRender) this.receiver).LIZLLL(p0, p1));
    }
}

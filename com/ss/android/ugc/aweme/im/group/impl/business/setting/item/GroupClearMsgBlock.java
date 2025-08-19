package com.ss.android.ugc.aweme.im.group.impl.business.setting.item;

import X.C0FQ7;
import X.C396220FYr;
import X.C396230FYs;
import Y.ACListenerS45S0100000_8;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupClearMsgBlock extends CommonSettingTextBlock<GroupClearMsgBlock> {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
    public final void LJJIZ() {
        new C396220FYr(this.f3733t).report();
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        Lazy lazy = IMClearMsgSetting.LIZIZ;
        String strLJ = ((C396230FYs) lazy.getValue()).LJ();
        String str = "";
        if (strLJ == null) {
            strLJ = "";
        }
        duxActionSheetBuilder.addAction(null, strLJ, AFLambdaS421S0000000_8.get$arr$(88));
        String strLIZLLL = ((C396230FYs) lazy.getValue()).LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        duxActionSheetBuilder.addHighlightAction(strLIZLLL, new ALambdaS945S0100000_8(this, 43));
        String strLIZ = ((C396230FYs) lazy.getValue()).LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        duxActionSheetBuilder.LIZJ = str;
        duxActionSheetBuilder.LJ = new ACListenerS45S0100000_8(this, 25);
        DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
        FragmentManager fragmentManagerLJIILL = LJIILL();
        if (fragmentManagerLJIILL != null) {
            duxActionSheetBuild.show(fragmentManagerLJIILL, "group_clearMsgSheet");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupClearMsgBlock(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }
}

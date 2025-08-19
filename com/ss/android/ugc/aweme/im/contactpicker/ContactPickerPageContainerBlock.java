package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1832310xfm;
import X.C0FEJ;
import X.C394640FSp;
import X.InterfaceC375290Egm;
import X.InterfaceC390660FDh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.RelationType;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class ContactPickerPageContainerBlock extends AbstractC1832310xfm<ContactPickerPageContainerBlock, FrameLayout.LayoutParams> {
    public final C0FEJ u;
    public final List<InterfaceC390660FDh> v;
    public final ContactPickerPageBlock[] w;

    @Override // X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832310xfm
    public final RelationType LJJIJLIJ() {
        return RelationType.INDEPENDENT;
    }

    @Override // X.AbstractC1832310xfm
    public final ViewGroup.MarginLayoutParams LJJIJL() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        Object objLIZ;
        super.onCreate();
        C394640FSp c394640FSp = this.d;
        if (c394640FSp != null) {
            objLIZ = c394640FSp.LIZ(InterfaceC375290Egm.class);
        } else {
            objLIZ = null;
        }
        InterfaceC375290Egm interfaceC375290Egm = (InterfaceC375290Egm) objLIZ;
        if (interfaceC375290Egm == null || BuildersKt__Builders_commonKt.launch$default(this, null, null, new ContactPickerPageContainerBlock$onCreate$1$1(interfaceC375290Egm, this, null), 3, null) == null) {
            IMLog2.LIZJ(IMModuleTag.CONTACT_PICKER, "ContactPickerPageContainerBlock TitleControl not found");
        }
    }

    public ContactPickerPageContainerBlock(C0FEJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.u = params;
        List<InterfaceC390660FDh> list = params.LIZ;
        this.v = list;
        this.w = new ContactPickerPageBlock[list.size()];
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        return new FrameLayout(context);
    }
}

package com.ss.android.ugc.aweme.im.group.impl.business.setting.util;

import X.C08U0;
import X.C1843530xxs;
import X.C390730FDo;
import X.C390810FDw;
import X.C562980Lvp;
import X.C999403oj;
import X.InterfaceC2166408Tz;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GroupMemberCommonCellAvatarRender implements C08U0 {
    public final InterfaceC2166408Tz LIZ;
    public final C999403oj<ImImageView> LIZIZ = new C999403oj<>(AFLambdaS360S0000000_8.get$arr$(209));
    public final C999403oj<ImImageView> LIZJ = new C999403oj<>(AFLambdaS360S0000000_8.get$arr$(208));
    public final C999403oj<RemoteImageView> LIZLLL = new C999403oj<>(AFLambdaS354S0000000_2.get$arr$(143));

    @Override // X.C08U0
    public final InterfaceC2166408Tz LIZ() {
        return this.LIZ;
    }

    public GroupMemberCommonCellAvatarRender(InterfaceC2166408Tz interfaceC2166408Tz) {
        this.LIZ = interfaceC2166408Tz;
    }

    @Override // X.C08U0
    public final void LIZJ(IMContact contact) {
        C390810FDw property = C390730FDo.s;
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!(contact instanceof IMMember)) {
            contact = null;
        }
        IMMember iMMember = (IMMember) contact;
        if (iMMember != null && iMMember.isAI()) {
            property.LIZ = true;
            property.LIZIZ = 7.5f;
            property.LIZJ = 3.0f;
            return;
        }
        property.LIZ = false;
    }

    @Override // X.C08U0
    public final void LIZIZ(IMContact contact, FrameLayout decorationContainer) {
        IMMember iMMember;
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(decorationContainer, "decorationContainer");
        for (View view : ViewExtensionKt.LIZ(decorationContainer)) {
            int id = view.getId();
            if (id == R.id._3___res_0x7f0ac48a) {
                C999403oj<ImImageView> c999403oj = this.LIZIZ;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.exview.ImImageView");
                c999403oj.LIZIZ(view);
            } else if (id == R.id.vk) {
                C999403oj<ImImageView> c999403oj2 = this.LIZJ;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.exview.ImImageView");
                c999403oj2.LIZIZ(view);
            } else if (id == R.id.k3u) {
                C999403oj<RemoteImageView> c999403oj3 = this.LIZLLL;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.ui.RemoteImageView");
                c999403oj3.LIZIZ(view);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(decorationContainer);
        if ((contact instanceof IMMember) && (iMMember = (IMMember) contact) != null) {
            ImageView imageView = (ImageView) this.LIZIZ.LIZ(decorationContainer);
            if (C1843530xxs.LIZ(imageView, iMMember.getImUser())) {
                decorationContainer.addView(imageView);
            } else {
                this.LIZIZ.LIZIZ(imageView);
            }
            if (GroupMemberManager.LJ.contains(iMMember.getSecUid())) {
                decorationContainer.addView(this.LIZJ.LIZ(decorationContainer));
            }
            if (iMMember.isAI()) {
                ImageView imageView2 = (ImageView) this.LIZLLL.LIZ(decorationContainer);
                C562980Lvp.LIZ(decorationContainer.getContext(), imageView2);
                decorationContainer.addView(imageView2);
            }
        }
    }
}

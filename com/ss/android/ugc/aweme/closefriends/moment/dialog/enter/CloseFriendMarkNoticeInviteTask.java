package com.ss.android.ugc.aweme.closefriends.moment.dialog.enter;

import X.AbstractC19823812aX;
import X.C112J;
import X.C194921117s;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendMarkNoticeInviteTask extends AbstractC19823812aX<DialogFragment> {
    public final Lazy b;
    public final Lazy c;

    public CloseFriendMarkNoticeInviteTask() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS327S0000000_29.get$arr$(204));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 145));
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (((String) this.c.getValue()).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch dialog, CloseFriendMarkNoticeInviteTask canShowBySync=");
        sb.append(z);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        return z;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        EnsureManager.ensureNotReachHere("CloseFriendMarkNoticeInviteTask show dialog");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null || (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) == null) {
            return null;
        }
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = new CloseFriendsInviteDialogConfig("notice_popup", "notification_notice_popup");
        closeFriendsInviteDialogConfig.setHighLightUid((String) this.c.getValue());
        closeFriendsInviteDialogConfig.setInsertUid((String) this.c.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch dialog, CloseFriendMarkNoticeInviteTask showPopView, noticeId=");
        sb.append((String) this.c.getValue());
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        return C194921117s.LIZIZ.LJIILLIIL(supportFragmentManager, "", closeFriendsInviteDialogConfig, null);
    }
}

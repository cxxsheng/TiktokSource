package com.ss.android.ugc.aweme.share.improve.channel;

import X.AbstractC20673315oG;
import X.C20673115oE;
import X.C817760Vvn;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class CopyLinkChannel extends PureLogicChannel {
    public final int a;
    public final SharePackage b;

    @Override // X.InterfaceC1094210eTI
    public int LJIIJ() {
        return R.drawable.__res_0x7f084780;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return "copy";
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11804e);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public CopyLinkChannel(int i, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.a = i;
        this.b = sharePackage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean LIZ(C20673115oE content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkSharePlatformAction(this.a, this.b, null, 0 == true ? 1 : 0, 12).execute(context, this.b);
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (content instanceof C20673115oE) {
            return LIZ((C20673115oE) content, context);
        }
        return false;
    }
}

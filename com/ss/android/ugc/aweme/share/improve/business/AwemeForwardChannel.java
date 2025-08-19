package com.ss.android.ugc.aweme.share.improve.business;

import X.AbstractC20673315oG;
import X.C1092180eQ1;
import X.C20673215oF;
import X.C20693015rR;
import X.C20693115rS;
import X.InterfaceC1094210eTI;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AwemeForwardChannel implements InterfaceC1094210eTI, ByteXGenericLifecycleObserver {
    public static final String a = ChannelKey.forward.getValue();

    @Override // X.InterfaceC1094210eTI
    public final boolean LIZIZ(C20673215oF content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LIZLLL() {
        return R.drawable.__res_0x7f08335d;
    }

    @Override // X.InterfaceC1094210eTI
    public final int LJIIJ() {
        return R.drawable.__res_0x7f08335d;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIIJJI(C20693115rS content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final float LJIIL() {
        return 0.34f;
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJIILIIL(C20693015rR content, Context context) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean s2() {
        return false;
    }

    @Override // X.InterfaceC1094210eTI
    public final String key() {
        return a;
    }

    @Override // X.InterfaceC1094210eTI
    public final String label() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1132fd);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC1094210eTI
    public final String LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean isInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1094210eTI
    public final void LJII(boolean z, RemoteImageView remoteImageView) {
        C1092180eQ1.LIZ(this, remoteImageView, z);
    }

    @Override // X.InterfaceC1094210eTI
    public final boolean LJI(Context context, AbstractC20673315oG content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (ComplianceServiceProvider.teenModeService().isEnableShowTeenageTip(R.string.__res_0x7f1188cd)) {
            return false;
        }
        throw null;
    }
}

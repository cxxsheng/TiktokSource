package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.C1081400e8d;
import X.C1085200eEl;
import X.C1085280eEt;
import X.C1HEQ;
import X.C21629419e5;
import X.C21629519e6;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import X.InterfaceC2238708j8;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.ShareActionService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DeleteModel extends ShareChannelModel {
    public static final List<? extends InterfaceC1082590eAY> w = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.forward, SceneType.timerAweme, SceneType.isprivate, SceneType.others});
    public final ChannelKey u = ChannelKey.delete;
    public final int v = 3;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.u;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends ShareChannelItem> LJIILIIL() {
        return DeleteItem.class;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final int LJIIZILJ() {
        return this.v;
    }

    @Override // X.InterfaceC1088310eJm
    public final C1HEQ getIcon() {
        return new C1HEQ("default", R.drawable.__res_0x7f0859d4, R.drawable.__res_0x7f0859d4);
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel, X.InterfaceC1088310eJm
    public final C1HEQ LIZLLL() {
        return new C1HEQ("default", R.drawable.__res_0x7f082f63, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
    }

    @Override // X.AbstractC1069140dor
    public final boolean LJI() {
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        if (!C1085280eEt.LIZ(w, this.k) || !C21629519e6.LJJJJLL(awemeLIZ)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJIJJ() {
        return new C1HEQ("default", R.drawable.__res_0x7f082f60, R.color.__res_0x7f06028a, R.color.__res_0x7f060289);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0eEl] */
    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1085200eEl LJIJJLI() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new C1085200eEl(R.string.__res_0x7f11230c, "default");
        }
        return (C1085200eEl) callScope.getCallResult().value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, X.1HEQ] */
    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final C1HEQ LJJII() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new C1HEQ("default", R.drawable.__res_0x7f082f62, R.color.__res_0x7f0601ae, R.color.__res_0x7f0601ad);
        }
        return (C1HEQ) callScope.getCallResult().value;
    }

    @Override // com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel
    public final SheetAction LJIILL() {
        String string;
        int i;
        boolean z;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        String string2;
        Bundle extras4;
        Bundle extras5;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8LIZJ = C1081400e8d.LIZJ(this);
        SharePackage sharePackageLJJ = LJJ();
        String str = "";
        if (sharePackageLJJ == null || (extras5 = sharePackageLJJ.getExtras()) == null || (string = extras5.getString(ExtraKey.enterFrom.getValue(), "")) == null) {
            string = "";
        }
        SharePackage sharePackageLJJ2 = LJJ();
        if (sharePackageLJJ2 != null && (extras4 = sharePackageLJJ2.getExtras()) != null) {
            i = extras4.getInt(ExtraKey.pageType.getValue(), 0);
        } else {
            i = 0;
        }
        SharePackage sharePackageLJJ3 = LJJ();
        if (sharePackageLJJ3 != null && (extras3 = sharePackageLJJ3.getExtras()) != null && (string2 = extras3.getString(ExtraKey.forwardPageType.getValue(), "")) != null) {
            str = string2;
        }
        SharePackage sharePackageLJJ4 = LJJ();
        if (sharePackageLJJ4 != null && (extras2 = sharePackageLJJ4.getExtras()) != null) {
            z = extras2.getBoolean(ExtraKey.privateType.getValue(), false);
        } else {
            z = false;
        }
        ShareActionService shareActionServiceLJJJLIIL = ShareActionImpl.LJJJLIIL();
        Aweme awemeLIZ = C1081400e8d.LIZ(this);
        Intrinsics.checkNotNull(interfaceC2238708j8LIZJ);
        SharePackage sharePackageLJJ5 = LJJ();
        if (sharePackageLJJ5 != null) {
            extras = sharePackageLJJ5.getExtras();
        } else {
            extras = null;
        }
        return shareActionServiceLJJJLIIL.LIZJ(awemeLIZ, interfaceC2238708j8LIZJ, string, i, str, extras, z);
    }
}

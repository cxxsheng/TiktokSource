package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.directinvite;

import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DirectInviteParseSlice implements ParserSliceFactory<DirectInviteContent> {
    public static volatile DirectInviteParseSlice LIZ;

    public static DirectInviteParseSlice LJ() {
        if (LIZ == null) {
            synchronized (DirectInviteParseSlice.class) {
                if (LIZ == null) {
                    LIZ = new DirectInviteParseSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<DirectInviteContent>> LIZLLL() {
        return new MonitorPipeLine<SharePackage, C579520MhP<DirectInviteContent>>() { // from class: X.0MhO
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<DirectInviteContent>> LIZLLL(SharePackage sharePackage, C1847130y3g shareContext) {
                SharePackage input = sharePackage;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                DirectInviteContent directInviteContentFromSharePackage = DirectInviteContent.Companion.fromSharePackage(input);
                HashMap map = new HashMap();
                String string = input.getExtras().getString("room_privacy");
                if (C1748690vUu.LIZ(string)) {
                    Intrinsics.checkNotNull(string);
                    map.put("a:s_ktv_room_privacy", string);
                }
                if (input.getExtras().getBoolean("im_d_r_show_inner_push", false)) {
                    map.put("a:s_awe_dr_show_push", ProfileManager.VERSION);
                }
                Observable<C579520MhP<DirectInviteContent>> observableJust = Observable.just(new C579520MhP(directInviteContentFromSharePackage, map, (List) null, 12));
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("direct_invite", input.getItemType());
    }
}

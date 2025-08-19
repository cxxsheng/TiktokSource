package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.group;

import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupParserSlice implements ParserSliceFactory<GroupInviteContent> {
    public static volatile GroupParserSlice LIZ;

    public static GroupParserSlice LJ() {
        if (LIZ == null) {
            synchronized (GroupParserSlice.class) {
                if (LIZ == null) {
                    LIZ = new GroupParserSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<GroupInviteContent>> LIZLLL() {
        return new MonitorPipeLine<SharePackage, C579520MhP<GroupInviteContent>>() { // from class: X.0Mgg
            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final String LIZIZ() {
                return "group_invite_parser";
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
            public final Observable<C579520MhP<GroupInviteContent>> LIZLLL(SharePackage sharePackage, C1847130y3g shareContext) {
                SharePackage input = sharePackage;
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter(shareContext, "shareContext");
                GroupInviteContent groupInviteContentFromSharePackage = GroupInviteContent.Companion.fromSharePackage(input);
                if (groupInviteContentFromSharePackage == null) {
                    Observable<C579520MhP<GroupInviteContent>> observableEmpty = Observable.empty();
                    Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                    return observableEmpty;
                }
                Observable<C579520MhP<GroupInviteContent>> observableJust = Observable.just(new C579520MhP(groupInviteContentFromSharePackage, MapsKt__MapsKt.hashMapOf(TuplesKt.to("a:group_invite", ProfileManager.VERSION)), (List) null, 12));
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        return TextUtils.equals("group", input.getItemType());
    }
}

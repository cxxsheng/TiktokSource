package com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.biz.live;

import X.AbstractC579110Mgk;
import X.C1847130y3g;
import X.C579520MhP;
import X.InterfaceC2397151Ily;
import android.text.TextUtils;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class LiveParseSlice implements ParserSliceFactory<BaseContent> {
    public static volatile LiveParseSlice LIZ;

    public static LiveParseSlice LJ() {
        if (LIZ == null) {
            synchronized (LiveParseSlice.class) {
                if (LIZ == null) {
                    LIZ = new LiveParseSlice();
                }
            }
        }
        return LIZ;
    }

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<BaseContent>> LIZLLL() {
        return ShareLiveContentParsePipeLine.LIZ;
    }

    public static final class ShareLiveContentParsePipeLine extends AbstractC579110Mgk<BaseContent> {
        public static final ShareLiveContentParsePipeLine LIZ = new ShareLiveContentParsePipeLine();

        /* JADX WARN: Multi-variable type inference failed */
        @Override // X.AbstractC579110Mgk
        public final BaseContent LJ(SharePackage input, C1847130y3g shareContext) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(shareContext, "shareContext");
            if (input.isFeedLiveShare()) {
                return FeedLiveShareContent.Companion.fromSharePackage(input);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            PlatformAbility.LIZIZ.getShare().parseLiveShareMediaPath(input, new ALambdaS918S0100000_34(objectRef, (Ref.ObjectRef<String>) 861), new ALambdaS897S0100000_13(objectRef, 529));
            BaseContent baseContent = (BaseContent) objectRef.element;
            if (baseContent == null) {
                return ShareLiveContent.fromSharePackage(input);
            }
            return baseContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory
    public final boolean LIZJ(SharePackage input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        if (!TextUtils.equals("live", input.getItemType())) {
            return false;
        }
        IShareAbility share = PlatformAbility.LIZIZ.getShare();
        if (share != null && Intrinsics.areEqual(share.isLiveAnnounceBullet(input), Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}

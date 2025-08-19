package com.ss.android.ugc.aweme.share.improve.pkg;

import X.C1087670eIk;
import X.C1094370eTY;
import X.C20662215mT;
import X.C20677715oy;
import X.InterfaceC1084240eDD;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.OutsideShareChannelModel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CollectionFolderSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public static boolean LIZLLL() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionFolderSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public final CommandSharePlatformChannel LJ(IntentChannel intentChannel) {
        return new CommandSharePlatformChannel(44, this, intentChannel, (C20662215mT) null, 16);
    }

    public final void LJFF(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CommonSharePanel.Builder builder = new CommonSharePanel.Builder(activity, this, C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.0hVf
            @Override // X.InterfaceC1084240eDD
            public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZ(Context context, SharePackage sharePackage) {
                C1091790ePO.LIZ(sharePackage, context);
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                C1091790ePO.LIZJ(sharePackage, context);
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                C1091790ePO.LIZIZ(this, sharePackage, context);
            }
        }, null, 44));
        builder.setSchemaType(44);
        builder.LIZIZ(new ImChannel(4, this, "", 0));
        int i = builder.LJI;
        OutsideShareChannelModel outsideShareChannelModel = new OutsideShareChannelModel(new WechatChannel());
        Lazy<Map<String, String>> lazy = CommandSharePlatformChannel.g;
        outsideShareChannelModel.LJJIIJZLJL(C1094370eTY.LIZ(i));
        OutsideShareChannelModel outsideShareChannelModel2 = new OutsideShareChannelModel(new WechatMomentChannel());
        outsideShareChannelModel2.LJJIIJZLJL(C1094370eTY.LIZ(i));
        OutsideShareChannelModel outsideShareChannelModel3 = new OutsideShareChannelModel(new QQChannel());
        outsideShareChannelModel3.LJJIIJZLJL(C1094370eTY.LIZ(i));
        OutsideShareChannelModel outsideShareChannelModel4 = new OutsideShareChannelModel(new QzoneChannel());
        outsideShareChannelModel4.LJJIIJZLJL(C1094370eTY.LIZ(i));
        OutsideShareChannelModel outsideShareChannelModel5 = new OutsideShareChannelModel(new WeiboChannel(null, null, 3, null));
        outsideShareChannelModel5.LJJIIJZLJL(C1094370eTY.LIZ(i));
        builder.LIZJ(CollectionsKt__CollectionsKt.arrayListOf(outsideShareChannelModel, outsideShareChannelModel2, outsideShareChannelModel3, outsideShareChannelModel4, outsideShareChannelModel5));
        if (getExtras().getBoolean("report_enable", false) && LIZLLL()) {
            builder.LIZLLL(new C20677715oy());
        }
        new CommonSharePanel(builder).LIZ(AFLambdaS399S0000000_41.get$arr$(84));
    }
}

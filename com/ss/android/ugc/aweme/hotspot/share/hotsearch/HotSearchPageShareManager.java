package com.ss.android.ugc.aweme.hotspot.share.hotsearch;

import X.C1081320e8V;
import X.C1087670eIk;
import X.C1094370eTY;
import X.C786970UnE;
import X.InterfaceC1084240eDD;
import X.InterfaceC20708915u0;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hotspot.share.longimage.channel.LongImageChannelModel;
import com.ss.android.ugc.aweme.hotspot.share.longimage.presenter.LongImageMixDataFetcher;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.OutsideShareChannelModel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class HotSearchPageShareManager {
    public static final HotSearchPageShareManager LIZ = new HotSearchPageShareManager();

    public static OutsideShareChannelModel LIZ(IntentChannel intentChannel, int i) {
        OutsideShareChannelModel outsideShareChannelModel = new OutsideShareChannelModel(intentChannel);
        Lazy<Map<String, String>> lazy = CommandSharePlatformChannel.g;
        outsideShareChannelModel.LJJIIJZLJL(C1094370eTY.LIZ(i));
        return outsideShareChannelModel;
    }

    public static void LIZIZ(Activity activity, InterfaceC20708915u0 params) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        int iIntValue = params.getShareSchemaType().intValue();
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.LIZIZ = params.getShareScene();
        builder.itemType("web");
        builder.LIZJ("im_image_path", params.getShareThumbImage());
        builder.LIZJ("thumb_url", params.getShareThumbImage());
        builder.LIZJ("share_id", params.getShareId());
        builder.LIZJ("share_scene", params.getShareScene());
        builder.LIZJ("command_placeholder", params.getCommandPlaceholder());
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("msgType", Integer.valueOf(params.getImMsgType().intValue()));
        pairArr[1] = TuplesKt.to("msgContent", new JSONObject(params.getImMsgContent()));
        String logExtra = params.getLogExtra();
        if (logExtra == null) {
            objCreateFailure = null;
        } else {
            try {
                objCreateFailure = C786970UnE.LIZLLL(new JSONObject(logExtra));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.sha.hot1.hot35", "glex", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
        }
        pairArr[2] = TuplesKt.to("logExtra", objCreateFailure);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(pairArr)));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        builder.LIZJ("im_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        CommonSharePanel.Builder builder2 = new CommonSharePanel.Builder(activity, new LinkDefaultSharePackage(builder), C1087670eIk.LIZ(new InterfaceC1084240eDD() { // from class: X.15qB
            @Override // X.InterfaceC1084240eDD
            public final void LIZ(Context context, SharePackage sharePackage) {
                C1091790ePO.LIZ(sharePackage, context);
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZIZ(Context context, SharePackage sharePackage) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                LIZLLL(null, null, sharePackage, context);
            }

            @Override // X.InterfaceC1084240eDD
            public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC1084240eDD
            public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "trending_topic_search");
                eventMapBuilderNewBuilder.appendParam("duration", l);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_more_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.share.HotspotShareAppLog", "com.ss.android.ugc.aweme.hotspot.share.HotspotShareAppLog", "exitMoreButton", "(Ljava/lang/Long;)V", "0");
                C20685415qD.LIZ.getClass();
                LongImageMixDataFetcher longImageMixDataFetcher = C20685415qD.LIZIZ;
                if (longImageMixDataFetcher != null) {
                    Disposable disposable = longImageMixDataFetcher.LIZJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    longImageMixDataFetcher.LIZJ = null;
                }
                C20685415qD.LIZIZ = null;
                C20685415qD.LIZJ = null;
            }
        }, null, Integer.valueOf(iIntValue)));
        builder2.setSchemaType(iIntValue);
        builder2.LJIIL = true;
        ShareDependService.LIZ.getClass();
        ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(builder2.LIZIZ, "", -1, null);
        if (imChannelLJJJI != null) {
            builder2.LIZIZ(imChannelLJJJI);
        }
        LIZ.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(LIZ(new WechatChannel(), iIntValue));
        arrayList.add(LIZ(new WechatMomentChannel(), iIntValue));
        arrayList.add(LIZ(new QQChannel(), iIntValue));
        arrayList.add(LIZ(new QzoneChannel(), iIntValue));
        arrayList.add(LIZ(new WeiboChannel(null, null, 3, null), iIntValue));
        builder2.LIZJ(arrayList);
        ArrayList arrayList2 = new ArrayList();
        if (params.isShowBuildImage()) {
            arrayList2.add(new LongImageChannelModel(params));
        }
        builder2.LJ(arrayList2);
        new CommonSharePanel(builder2).LIZ(new ALambdaS926S0100000_42(params, 235));
    }
}

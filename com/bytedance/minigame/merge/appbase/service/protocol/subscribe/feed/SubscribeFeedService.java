package com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed;

import X.C0JDC;
import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedSettingInfoModel;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class SubscribeFeedService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public abstract void getSubscribeFeedInfo(Function1<? super SubscribeFeedSettingInfoModel, Unit> function1);

    public abstract void getSubscribeFeedStatus(String str, SubscribeFeedModel subscribeFeedModel, Function3<? super Boolean, ? super Integer, ? super String, Unit> function3);

    public abstract Boolean getUserSubscribeStatus();

    public abstract void preloadExitSubscribeDialog(JSONObject jSONObject);

    public abstract void requestSubscribeFeed(SubscribeFeedModel subscribeFeedModel, Function2<? super Integer, ? super String, Unit> function2);

    public abstract void requestUnsubscribeFeed(SubscribeFeedModel subscribeFeedModel, Function2<? super Integer, ? super String, Unit> function2);

    public abstract void showCpSubscribeFeedDialog(Activity activity, C0JDC c0jdc, String str, SubscribeFeedModel subscribeFeedModel);

    public abstract void showExitSubscribeDialog(C0JDC c0jdc);

    public abstract void showInternalSubscribeFeedDialog(Activity activity, C0JDC c0jdc, String str, SubscribeFeedModel subscribeFeedModel, SubscribeFeedTemplateModel subscribeFeedTemplateModel);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeFeedService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

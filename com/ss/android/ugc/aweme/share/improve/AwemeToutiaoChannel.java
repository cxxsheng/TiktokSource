package com.ss.android.ugc.aweme.share.improve;

import X.AnonymousClass1869;
import X.C1093370eRw;
import X.C1280360jJX;
import X.C20673115oE;
import X.C20703015t3;
import X.C20717315vM;
import X.C20717415vN;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wttsharesdk.TTSDKUtils;
import com.bytedance.wttsharesdk.ToutiaoShareObject;
import com.bytedance.wttsharesdk.entity.MultiImageEntity;
import com.bytedance.wttsharesdk.entity.RepostEntity;
import com.google.common.collect.ImmutableList;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import com.ss.android.ugc.aweme.sharer.ext.ToutiaoChannel;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes38.dex */
public final class AwemeToutiaoChannel extends ForwardChannel {
    public static final ImmutableList<String> c;
    public final String b;

    public AwemeToutiaoChannel() {
        this(0);
    }

    static {
        ImmutableList<String> immutableListOf = ImmutableList.of("@%s 发了一个抖音短视频，你尽管点开，不好看算我输！戳这里>>", "看了这么多抖音，还是@%s的最好玩了", "嘘！悄悄点开@%s这个抖音短视频就好。", "好看的皮囊千篇一律，@%s的抖音百看不腻！", "@[%s]的这个抖音短视频富含100吨的有趣，请迅速拆包食用！", "@%s的这个抖音短视频富含100吨的有趣，请迅速拆包食用！", "这可能是@%s最想让你看到的一条抖音了！", "一刷到@%s的抖音就想到你了, 一起来看看?");
        Intrinsics.checkNotNullExpressionValue(immutableListOf, "of(...)");
        c = immutableListOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AwemeToutiaoChannel(int i) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "fc169c8d3a2eec4a";
        }
        String appKey = (String) callScope.getCallResult().value;
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        super(new ToutiaoChannel());
        this.b = appKey;
    }

    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel
    public final boolean LIZ(C20673115oE content, Context context) throws JSONException {
        UrlModel urlModel;
        boolean z;
        C20717315vM c20717315vM;
        String string;
        String string2;
        ArrayList<Uri> arrayList;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        C20717315vM c20717315vM2 = new C20717315vM();
        c20717315vM2.LIZ("sdk_app_key", this.b);
        c20717315vM2.LIZ("sdk_version", "1.0.0");
        c20717315vM2.LIZ("sdk_source", "aweme");
        C20717415vN c20717415vN = new C20717415vN(C1280360jJX.LIZIZ(context), c20717315vM2);
        ToutiaoShareObject toutiaoShareObject = new ToutiaoShareObject();
        RepostEntity repostEntity = new RepostEntity();
        repostEntity.url = content.LIZLLL;
        Serializable serializableLIZIZ = content.LIZIZ("video_cover");
        if (serializableLIZIZ instanceof UrlModel) {
            urlModel = (UrlModel) serializableLIZIZ;
        } else {
            urlModel = null;
        }
        repostEntity.cover_url = C20703015t3.LIZJ(urlModel);
        String str = content.LIZJ;
        String strLIZJ = content.LIZJ("nick_name");
        if (strLIZJ != null && str != null) {
            AnonymousClass1869<String> it = c.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                Intrinsics.checkNotNull(next);
                String str2 = String.format(next, Arrays.copyOf(new Object[]{str}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                if (TextUtils.equals(str2, strLIZJ)) {
                    repostEntity.title = str;
                    z = true;
                    break;
                }
            }
            z = true;
            String str3 = String.format("@%s:%s", Arrays.copyOf(new Object[]{strLIZJ, str}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            repostEntity.title = str3;
        } else {
            z = true;
            String str32 = String.format("@%s:%s", Arrays.copyOf(new Object[]{strLIZJ, str}, 2));
            Intrinsics.checkNotNullExpressionValue(str32, "format(...)");
            repostEntity.title = str32;
        }
        repostEntity.is_video = z;
        toutiaoShareObject.mRepostEntity = repostEntity;
        RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("46080002", C1093370eRw.LIZ, null);
        if (c20717415vN.LIZ != null && (c20717315vM = c20717415vN.LIZIZ) != null && c20717315vM.LIZ.has("sdk_version") && c20717315vM.LIZ.has("sdk_source") && c20717315vM.LIZ.has("sdk_app_key")) {
            try {
                string = JSONObjectProtectorUtils.getString(c20717315vM.LIZ, "sdk_source");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.wttsharesdk.ent1.par22", "g", "org/json/JSONException", ProfileManager.VERSION);
                string = null;
            }
            if (!TextUtils.isEmpty(string)) {
                try {
                    string2 = JSONObjectProtectorUtils.getString(c20717315vM.LIZ, "sdk_app_key");
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.wttsharesdk.ent1.par22", "g", "org/json/JSONException", ProfileManager.VERSION);
                    string2 = null;
                }
                if (TTSDKUtils.isAppKeyValid(string2) && TTSDKUtils.isToutiaoInstalled(c20717415vN.LIZ) && TTSDKUtils.isAppSupportAPI(c20717415vN.LIZ, toutiaoShareObject.getShareType())) {
                    MultiImageEntity multiImageEntity = toutiaoShareObject.mMultiImageEntity;
                    if (multiImageEntity != null && (arrayList = multiImageEntity.imageList) != null && !TTSDKUtils.isImageListUriValid(arrayList)) {
                        return true;
                    }
                    Bundle bundle = new Bundle();
                    toutiaoShareObject.toBundle(bundle);
                    bundle.putAll(bundle);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c20717415vN.LIZ.getPackageName());
                    sb.append(".wttsharesdk.WttShareActivity");
                    ComponentName componentName = new ComponentName(c20717415vN.LIZ.getPackageName(), StringBuilderCache.release(sb));
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    intent.putExtra("toutiao_share_startactivity", c20717415vN.LIZ.getClass().getName());
                    intent.putExtra("toutiao_share_packagename", c20717415vN.LIZ.getPackageName());
                    intent.putExtra("toutiao_share_sdk_params", c20717415vN.LIZIZ.toString());
                    intent.putExtras(bundle);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(c20717415vN.LIZ, intent);
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}

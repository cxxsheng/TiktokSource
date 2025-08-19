package com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema;

import X.C1DDH;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.emoji.experiment.ImAIEmojiExp;
import com.ss.android.ugc.aweme.emoji.xemoji.generate.XEmojiGenerateHelper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.model.ArtStyleSingle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes44.dex */
public final class AIEmojiRoute extends BaseActionbarRoute {
    public static final C1DDH Companion = new Object() { // from class: X.1DDH
    };
    public final Lazy artStyleConf$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 213));

    private final ArtStyleSingle getArtStyleConf() {
        return (ArtStyleSingle) this.artStyleConf$delegate.getValue();
    }

    private final boolean isFestival() {
        return Intrinsics.areEqual(getParam("is_festival"), ProfileManager.VERSION);
    }

    public final ArtStyleSingle getArtStyle() {
        ArtStyleSingle artStyleSingle = (ArtStyleSingle) GsonUtil.LJII(ArtStyleSingle.class, getParam("art_style_conf"));
        if (Intrinsics.areEqual(getParam("random"), ProfileManager.VERSION)) {
            List<ArtStyleSingle> aIEmojiArtList = IMInternalProxy.get().getEmojiService().getAIEmojiArtList();
            if (!CollectionUtils.isEmpty(aIEmojiArtList)) {
                return (ArtStyleSingle) CollectionsKt___CollectionsKt.random(aIEmojiArtList, Random.Default);
            }
            return artStyleSingle;
        }
        return artStyleSingle;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (getArtStyleConf() == null) {
            return false;
        }
        if (isFestival()) {
            return true;
        }
        if (sessionInfo == null || !ImAIEmojiExp.LIZ() || sessionInfo.isConsultChat() || sessionInfo.isEnterpriseChat()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        String artId;
        String displayName;
        String url2;
        String strokeColor;
        String fillColor;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            return Boolean.FALSE;
        }
        String param = getParam("enter_method");
        Lazy lazy = XEmojiGenerateHelper.LIZ;
        String str = null;
        AIEmojiRouteParam aIEmojiRouteParam = new AIEmojiRouteParam(null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null);
        ArtStyleSingle artStyleConf = getArtStyleConf();
        if (artStyleConf != null) {
            artId = artStyleConf.getArtId();
        } else {
            artId = null;
        }
        aIEmojiRouteParam.setArtID(artId);
        ArtStyleSingle artStyleConf2 = getArtStyleConf();
        if (artStyleConf2 != null) {
            displayName = artStyleConf2.getDisplayName();
        } else {
            displayName = null;
        }
        aIEmojiRouteParam.setDisplayName(displayName);
        ArtStyleSingle artStyleConf3 = getArtStyleConf();
        if (artStyleConf3 != null) {
            url2 = artStyleConf3.getUrl();
        } else {
            url2 = null;
        }
        aIEmojiRouteParam.setArtUrl(url2);
        ArtStyleSingle artStyleConf4 = getArtStyleConf();
        if (artStyleConf4 != null) {
            strokeColor = artStyleConf4.getStrokeColor();
        } else {
            strokeColor = null;
        }
        aIEmojiRouteParam.setStrokeColor(strokeColor);
        ArtStyleSingle artStyleConf5 = getArtStyleConf();
        if (artStyleConf5 != null) {
            fillColor = artStyleConf5.getFillColor();
        } else {
            fillColor = null;
        }
        aIEmojiRouteParam.setFillColor(fillColor);
        aIEmojiRouteParam.setTaskID(getParam("task_id"));
        aIEmojiRouteParam.setTaskToken(getParam("task_token"));
        aIEmojiRouteParam.setActivityVideoType(getParam("activity_video_type"));
        String param2 = getParam("enter_from");
        if (param2 == null) {
            if (!isFestival()) {
                str = "chat";
            }
            param2 = str;
        }
        aIEmojiRouteParam.setEnterFrom(param2);
        aIEmojiRouteParam.setGroupID(getParam("group_id"));
        aIEmojiRouteParam.setParamsForActivity(getParam("params_for_activity"));
        aIEmojiRouteParam.setEnterMethod(param);
        aIEmojiRouteParam.setFestival(Boolean.valueOf(isFestival()));
        XEmojiGenerateHelper.LIZIZ(context, param, true, aIEmojiRouteParam);
        return Boolean.TRUE;
    }
}

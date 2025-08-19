package com.bytedance.xbridge.cn.gen;

import X.C0LAO;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.AnchorInteractionType;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge3_Creator_shareImageToStory {
    public static IDLXBridgeMethod create() {
        return new C0LAO() { // from class: X.0LAM
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                Float fValueOf;
                Float fValueOf2;
                Float fValueOf3;
                int iIntValue;
                Integer num;
                C0LAN params = (C0LAN) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    ownerActivity = ActivityStack.getTopActivity();
                }
                Intrinsics.checkNotNull(ownerActivity);
                Integer num2 = null;
                ShareImageToStoryModel shareImageToStoryModel = new ShareImageToStoryModel(new ArrayList(), "", "", "", false, new LinkedHashMap(), null, new ArrayList(), null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, new ArrayList());
                shareImageToStoryModel.setUrlList(CollectionsKt___CollectionsKt.toMutableList((Collection) params.getUrlList()));
                shareImageToStoryModel.setShareFromKey(params.getShareFromKey());
                shareImageToStoryModel.setShareFromType(params.getShareFromType());
                shareImageToStoryModel.setEnterFrom(params.getEnterFrom());
                shareImageToStoryModel.setUseGradientBackground(params.getUseGradientBackground());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<Map.Entry<String, Object>> it = params.getExtraInfo().entrySet().iterator();
                while (true) {
                    fValueOf = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, Object> next = it.next();
                    String key = next.getKey();
                    Object value = next.getValue();
                    if ((value instanceof String) && value != null) {
                        linkedHashMap.put(key, value);
                    }
                }
                shareImageToStoryModel.setExtraInfo(linkedHashMap);
                C0LAQ landingStrategy = params.getLandingStrategy();
                if (landingStrategy != null) {
                    LandingStrategy landingStrategy2 = new LandingStrategy(false, null, null);
                    landingStrategy2.setNoLanding(landingStrategy.getNoLanding());
                    landingStrategy2.setScheme(landingStrategy.getScheme());
                    shareImageToStoryModel.setLandingStrategy(landingStrategy2);
                }
                List<String> backgroundImageUrlList = params.getBackgroundImageUrlList();
                if (backgroundImageUrlList != null) {
                    shareImageToStoryModel.setBackgroundImageUrlList(CollectionsKt___CollectionsKt.toMutableList((Collection) backgroundImageUrlList));
                }
                shareImageToStoryModel.setEffectCategory(params.getEffectCategory());
                shareImageToStoryModel.setEffectId(params.getEffectId());
                shareImageToStoryModel.setEffectPanel(params.getEffectPanel());
                shareImageToStoryModel.setEffectStyleIndex(params.getEffectStyleIndex());
                shareImageToStoryModel.setTitle1(params.getTitle1());
                shareImageToStoryModel.setTitle2(params.getTitle2());
                shareImageToStoryModel.setMusicId(params.getMusicId());
                C0LAP anchor = params.getAnchor();
                if (anchor != null) {
                    String title = anchor.getTitle();
                    Number type = anchor.getType();
                    if ((type instanceof Integer) && (num = (Integer) type) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    String id = anchor.getId();
                    String tag = anchor.getTag();
                    String content = anchor.getContent();
                    String icon = anchor.getIcon();
                    Number source = anchor.getSource();
                    if (source instanceof Integer) {
                        num2 = (Integer) source;
                    }
                    shareImageToStoryModel.setAnchor(new Anchor(iIntValue, icon, title, id, tag, content, num2, true, null, AnchorInteractionType.ANCHOR_INTERACTION_TYPE_DEFAULT, new LinkedHashMap(), new LinkedHashMap()));
                }
                shareImageToStoryModel.setRelatedReviewContent(params.getRelatedReviewContent());
                shareImageToStoryModel.setStickerText(params.getStickerText());
                shareImageToStoryModel.setNeedImageIcon(params.getNeedImageIcon());
                Number width = params.getWidth();
                if (width != null) {
                    fValueOf2 = Float.valueOf(width.floatValue());
                } else {
                    fValueOf2 = null;
                }
                shareImageToStoryModel.setWidth(fValueOf2);
                Number height = params.getHeight();
                if (height != null) {
                    fValueOf3 = Float.valueOf(height.floatValue());
                } else {
                    fValueOf3 = null;
                }
                shareImageToStoryModel.setHeight(fValueOf3);
                Number musicDuration = params.getMusicDuration();
                if (musicDuration != null) {
                    fValueOf = Float.valueOf(musicDuration.floatValue());
                }
                shareImageToStoryModel.setMusicDuration(fValueOf);
                shareImageToStoryModel.setResourceUri(params.getResourceUri());
                shareImageToStoryModel.setUnmodifiablePublishParams(params.getUnmodifiablePublishParams());
                shareImageToStoryModel.setContentSource(params.getContentSource());
                shareImageToStoryModel.setEnterMethod(params.getEnterMethod());
                shareImageToStoryModel.setShootEnterFrom(params.getShootEnterFrom());
                PhotosShareSingleImageComposerKt.LJIIIIZZ(ownerActivity, shareImageToStoryModel, new AtomicBoolean(false), new VideoShareToDailyListener() { // from class: X.0L9B
                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onStart() {
                        ALog.i("ShareImageToStoryMethod", "onStart");
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final boolean onAllReady() {
                        ALog.i("ShareImageToStoryMethod", "onAllReady");
                        callback.onRawSuccess(null);
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onAnyFail() {
                        ALog.i("ShareImageToStoryMethod", "onAnyFail");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "startSharePhotos failed", null, 4, null);
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onBeforeCompose(Object obj) {
                        VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj);
                    }

                    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                    public final void onProgress(int i) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onProgress=");
                        sb.append(i);
                        ALog.i("ShareImageToStoryMethod", StringBuilderCache.release(sb));
                    }
                }, params.getEnterFrom(), "click", false, null);
            }
        };
    }
}

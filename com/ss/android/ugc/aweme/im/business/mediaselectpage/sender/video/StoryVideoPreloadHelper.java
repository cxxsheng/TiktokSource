package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video;

import X.C0MGX;
import X.C1751990vaE;
import X.C1752060vaL;
import X.C1900090zR6;
import X.C778970UaK;
import X.C778980UaL;
import android.content.Context;
import android.util.LruCache;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.StoryVideoPreloadHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.EncryptedVideoApiManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS111S0400000_34;
import kotlin.jvm.internal.ALambdaS27S1400000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StoryVideoPreloadHelper {
    public static final Lazy<StoryVideoPreloadHelper> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(437));
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(597));

    public final ConcurrentHashMap<String, Boolean> LIZIZ() {
        return (ConcurrentHashMap) this.LIZIZ.getValue();
    }

    public final void LIZLLL() {
        LIZIZ().clear();
        Iterator<Map.Entry<String, C1752060vaL>> it = C1751990vaE.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            C1752060vaL value = it.next().getValue();
            if (value != null) {
                value.LJJIIJ();
            }
        }
        C1751990vaE.LIZ.clear();
    }

    public static String LIZJ(Message message, String str) {
        String uuid = message.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        return C778970UaK.LIZ(new C778980UaL(uuid, str, SettingsManager.getInstance().getBooleanValue("im_video_encode_opt", true)));
    }

    public final void LIZ(Context context, Message message, StoryVideoContent storyVideoContent) {
        String tosKey;
        if (!this.LIZ && !storyVideoContent.hasLocalVideo()) {
            String str = EncryptedVideoApiManager.LIZ;
            EncryptedVideoContent video = storyVideoContent.getVideo();
            if (video == null || (tosKey = video.getTosKey()) == null) {
                tosKey = "";
            }
            EncryptedVideoApiManager.LIZLLL(tosKey, message, new ALambdaS111S0400000_34(this, message, context, storyVideoContent, 6));
        }
    }

    public final void LJ(final Context context, final Message msg, final StoryVideoContent content) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!content.hasLocalVideo()) {
            LruCache<String, String> lruCache = C0MGX.LIZ;
            if (!C1900090zR6.LIZ(C0MGX.LJFF(msg)) && C0MGX.LIZLLL(content, msg, false) == null) {
                if (msg.isSelf() && !CommonExtKt.LJJJJIZL(msg)) {
                    IMLog2.LJIIJ(IMModuleTag.IM_VIDEO_PRELOAD, "msg.isSelf && !msg.isSuccessSent()", null);
                    return;
                }
                if (content.getHasPlayerCached()) {
                    IMModuleTag iMModuleTag = IMModuleTag.IM_VIDEO_PRELOAD;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("content.hasPlayerCached is true msgUuid hasCode ");
                    sb.append(msg.getUuid().hashCode());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    LIZ(context, msg, content);
                    return;
                }
                final String uuid = msg.getUuid();
                uuid.toString();
                if (LIZIZ().get(uuid) != null && Intrinsics.areEqual(LIZIZ().get(uuid), Boolean.TRUE)) {
                    LIZ(context, msg, content);
                    IMLog2.LJIIJ(IMModuleTag.IM_VIDEO_PRELOAD, "doing preload skip", null);
                    return;
                } else {
                    ImTask.callInBackground("StoryVideoPreloadHelper_preloadIfNeed", new Callable() { // from class: X.0va7
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String tosKey;
                            boolean z;
                            this.LIZIZ().put(uuid, Boolean.TRUE);
                            DataLoaderHelper.DataLoaderCacheInfo cacheInfo = TTVideoEngine.getCacheInfo(String.valueOf(uuid.hashCode()));
                            if (cacheInfo != null) {
                                StoryVideoContent storyVideoContent = content;
                                long j = cacheInfo.mCacheSizeFromZero;
                                if (j > 0 && j == cacheInfo.mMediaSize) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                storyVideoContent.setHasPlayerCached(z);
                            }
                            IMModuleTag iMModuleTag2 = IMModuleTag.IM_VIDEO_PRELOAD;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("content.hasPlayerCached value is ");
                            sb2.append(content.getHasPlayerCached());
                            sb2.append(' ');
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                            if (!content.getHasPlayerCached()) {
                                StoryVideoPreloadHelper storyVideoPreloadHelper = this;
                                Message message = msg;
                                StoryVideoContent storyVideoContent2 = content;
                                Context context2 = context;
                                storyVideoPreloadHelper.getClass();
                                EncryptedVideoContent video = storyVideoContent2.getVideo();
                                String uuid2 = message.getUuid();
                                uuid2.toString();
                                String str = EncryptedVideoApiManager.LIZ;
                                if (video == null || (tosKey = video.getTosKey()) == null) {
                                    tosKey = "";
                                }
                                EncryptedVideoApiManager.LIZLLL(tosKey, message, new ALambdaS27S1400000_34(uuid2, storyVideoPreloadHelper, message, storyVideoContent2, context2, 5));
                            } else {
                                this.LIZ(context, msg, content);
                                this.LIZIZ().put(uuid, Boolean.FALSE);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
            }
        }
        IMLog2.LJIIJ(IMModuleTag.IM_VIDEO_PRELOAD, "has localVideo", null);
    }
}

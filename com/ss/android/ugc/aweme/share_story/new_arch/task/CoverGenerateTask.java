package com.ss.android.ugc.aweme.share_story.new_arch.task;

import X.AbstractC753930Tb2;
import X.C0LAA;
import X.C0R93;
import X.C0T42;
import X.C1898770zOy;
import X.C527300KfN;
import X.C542040L7n;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ComposerContainer;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Background;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class CoverGenerateTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        String uri;
        Object next;
        String creationId;
        String uri2;
        String str;
        UrlModel originCover;
        UrlModel originCover2;
        VideoComposer composer;
        int iIntValue;
        int iIntValue2;
        Background background;
        Integer complementaryColor;
        Background background2;
        Integer baseColor;
        BizData bizdata;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            uri = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof UploadAuthKeyConfig)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof UploadAuthKeyConfig)) {
            next = null;
        }
        UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) next;
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (next2 instanceof ShareDataOutput) {
                if (next2 != null) {
                    ShareDataOutput shareDataOutput = (ShareDataOutput) next2;
                    Iterator<T> it3 = args.LIZ.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next3 = it3.next();
                        if (next3 instanceof ShareDataInput) {
                            if (next3 != null) {
                                ShareDataInput shareDataInput = (ShareDataInput) next3;
                                Aweme aweme = shareDataInput.getAweme();
                                Context context = shareDataInput.getContext();
                                ShareVideoToStoryModel storyModel = shareDataOutput.getStoryModel();
                                if (storyModel != null && (bizdata = storyModel.getBizdata()) != null) {
                                    creationId = bizdata.getCreationId();
                                } else {
                                    creationId = null;
                                }
                                if (uploadAuthKeyConfig == null) {
                                    C0LAA.LIZIZ(aweme.getAid(), creationId, "CoverGenerateTask", "failed, authKeyConfig is null", true);
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                                    return;
                                }
                                Ref.IntRef intRef = new Ref.IntRef();
                                Ref.IntRef intRef2 = new Ref.IntRef();
                                ComposerContainer composer2 = shareDataOutput.getComposer();
                                if (composer2 != null && (composer = composer2.getComposer()) != null) {
                                    Canvas canvas = composer.getCanvas();
                                    if (canvas != null && (background2 = canvas.getBackground()) != null && (baseColor = background2.getBaseColor()) != null) {
                                        iIntValue = baseColor.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    intRef.element = iIntValue;
                                    Canvas canvas2 = composer.getCanvas();
                                    if (canvas2 != null && (background = canvas2.getBackground()) != null && (complementaryColor = background.getComplementaryColor()) != null) {
                                        iIntValue2 = complementaryColor.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    intRef2.element = iIntValue2;
                                }
                                Video video = aweme.getVideo();
                                if (video == null || (originCover2 = video.getOriginCover()) == null || (uri2 = originCover2.getUri()) == null) {
                                    uri2 = "";
                                }
                                if (!StringsKt__StringsKt.isBlank(uri2) && (str = (String) ((LinkedHashMap) C542040L7n.LIZ).get(uri2)) != null && str.length() != 0 && C1898770zOy.LIZ(str, false).exists()) {
                                    String aid = aweme.getAid();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("[hit cache. flow task. key=");
                                    Video video2 = aweme.getVideo();
                                    if (video2 != null && (originCover = video2.getOriginCover()) != null) {
                                        uri = originCover.getUri();
                                    }
                                    sb.append(uri);
                                    sb.append(']');
                                    C0LAA.LIZIZ(aid, creationId, "CoverGenerateTask", StringBuilderCache.release(sb), false);
                                    LIZLLL(shareDataOutput, nodeCallback, uploadAuthKeyConfig, str);
                                    return;
                                }
                                C0LAA.LIZIZ(aweme.getAid(), creationId, "CoverGenerateTask", "[start]", false);
                                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CoverGenerateTask$run$2(context, aweme, intRef, intRef2, creationId, nodeCallback, shareDataOutput, uploadAuthKeyConfig, null), 2, null);
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput");
    }

    public static final void LIZLLL(ShareDataOutput shareDataOutput, C0R93 c0r93, UploadAuthKeyConfig uploadAuthKeyConfig, String str) {
        Pair<Integer, Integer> pairLIZJ = C527300KfN.LIZJ(str);
        shareDataOutput.setCoverPath(str);
        shareDataOutput.setCoverWidth(pairLIZJ.getFirst());
        shareDataOutput.setCoverHeight(pairLIZJ.getSecond());
        c0r93.LIZIZ(uploadAuthKeyConfig, false);
    }
}

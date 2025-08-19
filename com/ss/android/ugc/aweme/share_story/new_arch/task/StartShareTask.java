package com.ss.android.ugc.aweme.share_story.new_arch.task;

import X.AbstractC753930Tb2;
import X.C0LAA;
import X.C0R93;
import X.C0T42;
import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ComposerContainer;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Background;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class StartShareTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        final String creationId;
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
            final VideoComposer composer = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShareDataOutput) {
                if (next != null) {
                    final ShareDataOutput shareDataOutput = (ShareDataOutput) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof ShareDataInput) {
                            if (next2 != null) {
                                ShareDataInput shareDataInput = (ShareDataInput) next2;
                                ShareVideoToStoryModel storyModel = shareDataOutput.getStoryModel();
                                if (storyModel != null && (bizdata = storyModel.getBizdata()) != null) {
                                    creationId = bizdata.getCreationId();
                                } else {
                                    creationId = null;
                                }
                                final Aweme aweme = shareDataInput.getAweme();
                                C0LAA.LIZIZ(aweme.getAid(), creationId, "StartShareTask", "[start]", false);
                                final Context context = shareDataInput.getContext();
                                final ShareVideoToStoryModel storyModel2 = shareDataOutput.getStoryModel();
                                if (storyModel2 == null) {
                                    return;
                                }
                                ComposerContainer composer2 = shareDataOutput.getComposer();
                                if (composer2 != null) {
                                    composer = composer2.getComposer();
                                }
                                final Ref.IntRef intRef = new Ref.IntRef();
                                final Ref.IntRef intRef2 = new Ref.IntRef();
                                if (composer != null) {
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
                                    C0LAA.LIZIZ(aweme.getAid(), creationId, "StartShareTask", "[load service]", false);
                                    final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
                                    if (iExternalService != null) {
                                        iExternalService.asyncService("share_video", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.share_story.new_arch.task.StartShareTask$run$3$1
                                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                            public final void onLoad(AsyncAVService service, long j) {
                                                Intrinsics.checkNotNullParameter(service, "service");
                                                IVideoComposerService iVideoComposerServiceVideoComposerService = iExternalService.videoComposerService();
                                                C0LAA.LIZIZ(aweme.getAid(), creationId, "StartShareTask", "[silent publish]", false);
                                                Context context2 = context;
                                                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                                                iVideoComposerServiceVideoComposerService.silentPublish((Activity) context2, composer, new StartShareTask$run$3$1$onLoad$1(storyModel2, aweme, shareDataOutput, intRef, intRef2, null), new ALambdaS588S0200000_12(aweme, context, 30));
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1181c5, context);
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
}

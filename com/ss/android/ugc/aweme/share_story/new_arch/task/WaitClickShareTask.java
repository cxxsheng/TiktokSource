package com.ss.android.ugc.aweme.share_story.new_arch.task;

import X.AbstractC753930Tb2;
import X.C0LAA;
import X.C0R93;
import X.C0T42;
import X.C542050L7o;
import X.C542080L7r;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ComposerContainer;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Text;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS17S2200000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class WaitClickShareTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, final C0R93 nodeCallback) {
        String creationId;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long jCurrentTimeMillis;
        String strJoinToString$default;
        String coverTos;
        BizData bizdata;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShareDataInput) {
                if (next != null) {
                    final ShareDataInput shareDataInput = (ShareDataInput) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof ShareDataOutput) {
                            if (next2 != null) {
                                final ShareDataOutput shareDataOutput = (ShareDataOutput) next2;
                                ShareVideoToStoryModel storyModel = shareDataOutput.getStoryModel();
                                if (storyModel != null && (bizdata = storyModel.getBizdata()) != null) {
                                    creationId = bizdata.getCreationId();
                                } else {
                                    creationId = null;
                                }
                                final Aweme aweme = shareDataInput.getAweme();
                                C0LAA.LIZIZ(aweme.getAid(), creationId, "WaitClickShareTask", "[start]", false);
                                boolean zIsDegradeTask = shareDataInput.isDegradeTask();
                                String coverPath = shareDataOutput.getCoverPath();
                                final boolean z5 = true;
                                if (coverPath != null && coverPath.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (!zIsDegradeTask && ((coverTos = shareDataOutput.getCoverTos()) == null || coverTos.length() == 0)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (shareDataOutput.getComposer() == null) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (shareDataOutput.getStoryModel() == null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (!z && !z2 && !z3 && !z4) {
                                    z5 = false;
                                }
                                boolean z6 = !z5;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                Long startTime = shareDataInput.getBizData().getStartTime();
                                if (startTime != null) {
                                    jCurrentTimeMillis = startTime.longValue();
                                } else {
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                }
                                long j = jCurrentTimeMillis2 - jCurrentTimeMillis;
                                if (z5) {
                                    ArrayList arrayList = new ArrayList();
                                    if (z) {
                                        arrayList.add("cover_generated_fail");
                                    }
                                    if (z2) {
                                        arrayList.add("cover_upload_fail");
                                    }
                                    if (z3) {
                                        arrayList.add("composer_error");
                                    }
                                    if (z4) {
                                        arrayList.add("model_error");
                                    }
                                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                } else {
                                    strJoinToString$default = "";
                                }
                                C542080L7r.LIZ(j, strJoinToString$default, z6, zIsDegradeTask);
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (next3 instanceof C542050L7o) {
                                        if (next3 != null) {
                                            C542050L7o c542050L7o = (C542050L7o) next3;
                                            final String str = creationId;
                                            Function2<String, List<? extends TextExtra>, Unit> function2 = new Function2<String, List<? extends TextExtra>, Unit>() { // from class: com.ss.android.ugc.aweme.share_story.new_arch.task.WaitClickShareTask$run$1
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }

                                                @Override // kotlin.jvm.functions.Function2
                                                public /* bridge */ /* synthetic */ Unit invoke(String str2, List<? extends TextExtra> list) {
                                                    boolean z7;
                                                    VideoComposer composer;
                                                    String content = str2;
                                                    List<? extends TextExtra> list2 = list;
                                                    Intrinsics.checkNotNullParameter(content, "content");
                                                    if (z5) {
                                                        nodeCallback.LIZJ(-1000, new Throwable("pre tasks error"));
                                                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1181c5, shareDataInput.getContext());
                                                    } else {
                                                        C0LAA.LIZIZ(aweme.getAid(), str, "WaitClickShareTask", "[share button clicked]", false);
                                                        if (content.length() > 0) {
                                                            z7 = true;
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        if (z7) {
                                                            ShareDataOutput shareDataOutput2 = shareDataOutput;
                                                            WaitClickShareTask waitClickShareTask = this;
                                                            ShareVideoToStoryModel storyModel2 = shareDataOutput2.getStoryModel();
                                                            if (storyModel2 != null) {
                                                                storyModel2.setPublishTitle(content);
                                                            }
                                                            ComposerContainer composer2 = shareDataOutput2.getComposer();
                                                            if (composer2 != null && (composer = composer2.getComposer()) != null) {
                                                                if (composer.getPublishConfig() == null) {
                                                                    composer.publishConfig(new ALambdaS17S2200000_12(content, (String) waitClickShareTask, (WaitClickShareTask) content, (String) list2, (List<? extends TextExtra>) 5));
                                                                } else {
                                                                    PublishConfig publishConfig = composer.getPublishConfig();
                                                                    if (publishConfig != null) {
                                                                        publishConfig.text(new ALambdaS17S2200000_12(content, (String) waitClickShareTask, (WaitClickShareTask) content, (String) list2, (List<? extends TextExtra>) 6));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        nodeCallback.LIZIZ(null, false);
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            };
                                            synchronized (c542050L7o) {
                                                if (c542050L7o.LIZ != null) {
                                                    String str2 = c542050L7o.LIZ;
                                                    if (str2 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("dialogInput");
                                                        str2 = null;
                                                    }
                                                    function2.invoke(str2, c542050L7o.LIZIZ);
                                                } else {
                                                    ((ArrayList) c542050L7o.LIZJ).add(function2);
                                                }
                                            }
                                            return;
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.share_story.new_arch.tools.ClickShareWaiter");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput");
    }

    public final void LIZLLL(String str, List<? extends TextExtra> list, Text text) {
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                text.mentionMarker(new ALambdaS485S0200000_12((TextExtra) it.next(), this, 277));
            }
        }
    }
}

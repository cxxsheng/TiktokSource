package com.ss.android.ugc.aweme.share_story.new_arch.task;

import X.AbstractC753930Tb2;
import X.C0LAA;
import X.C0R93;
import X.C0T42;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataOutput;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public final class DataProcessTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Pair pair;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShareDataOutput) {
                if (next != null) {
                    ShareDataOutput shareDataOutput = (ShareDataOutput) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof ShareDataInput) {
                            if (next2 != null) {
                                ShareDataInput shareDataInput = (ShareDataInput) next2;
                                Context context = shareDataInput.getContext();
                                Aweme aweme = shareDataInput.getAweme();
                                VideoShareToDailyListener callback = shareDataInput.getCallback();
                                String string = UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
                                String enterMethod = shareDataInput.getBizData().getEnterMethod();
                                String actionType = shareDataInput.getBizData().getActionType();
                                if (actionType == null) {
                                    actionType = "click";
                                }
                                ShareVideoToStoryModel shareVideoToStoryModelLJIJ = iToolsExternalBusinessServiceLJJJJZI.LJIJ(aweme, enterMethod, true, actionType);
                                if (shareVideoToStoryModelLJIJ.getBizdata() == null) {
                                    shareVideoToStoryModelLJIJ.setBizdata(new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null));
                                }
                                BizData bizdata = shareVideoToStoryModelLJIJ.getBizdata();
                                if (bizdata != null) {
                                    bizdata.setCreationId(string);
                                }
                                shareVideoToStoryModelLJIJ.setPublishTitle(null);
                                callback.onBeforeCompose(shareVideoToStoryModelLJIJ);
                                if (aweme.getVideo() != null && (pair = TuplesKt.to(Float.valueOf(r13.getWidth()), Float.valueOf(r13.getHeight()))) != null) {
                                    C0LAA.LIZIZ(aweme.getAid(), string, "DataProcessTask", "[start]", false);
                                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DataProcessTask$run$1(context, aweme, pair, shareVideoToStoryModelLJIJ, callback, shareDataInput, shareDataOutput, string, nodeCallback, null), 2, null);
                                    return;
                                } else {
                                    ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                                    C0LAA.LIZIZ(aweme.getAid(), string, "DataProcessTask", "failed. aweme video is null", true);
                                    return;
                                }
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

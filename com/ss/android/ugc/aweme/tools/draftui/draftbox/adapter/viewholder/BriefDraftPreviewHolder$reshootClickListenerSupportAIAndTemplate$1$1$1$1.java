package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import X.C421590GYg;
import X.C425720Gfv;
import X.C425730Gfw;
import X.C739390Ssg;
import X.C765500Tth;
import android.app.Activity;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.port.internal.draft.ReshootHelper;
import com.ss.android.ugc.aweme.property.MultiLoraExp;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1$1$1$1", f = "BriefDraftPreviewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BriefDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $it;
    public final /* synthetic */ View $itemView;
    public int label;
    public final /* synthetic */ BriefDraftPreviewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BriefDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1$1$1$1(View view, BriefDraftPreviewHolder briefDraftPreviewHolder, AwemeDraft awemeDraft, Continuation<? super BriefDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1$1$1$1> continuation) {
        super(2, continuation);
        this.$itemView = view;
        this.this$0 = briefDraftPreviewHolder;
        this.$it = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BriefDraftPreviewHolder$reshootClickListenerSupportAIAndTemplate$1$1$1$1(this.$itemView, this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long lValueOf;
        String strLIZLLL;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!MultiLoraExp.LIZ() && C765500Tth.LIZ() == 1349) {
                CreativeStyleToastFactory.LIZJ(this.$itemView.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f11860a));
                return Unit.INSTANCE;
            }
            BriefDraftPreviewHolder briefDraftPreviewHolder = this.this$0;
            AwemeDraft awemeDraft = this.$it;
            Pair<AVMusic, Integer> pairK2 = briefDraftPreviewHolder.k2();
            AVMusic first = pairK2.getFirst();
            pairK2.getSecond().intValue();
            C425730Gfw c425730Gfw = briefDraftPreviewHolder.x;
            if (first != null) {
                lValueOf = Long.valueOf(first.id);
            } else {
                lValueOf = null;
            }
            c425730Gfw.LIZJ = String.valueOf(lValueOf);
            C425730Gfw c425730GfwLIZ = C425720Gfv.LIZ(awemeDraft);
            C425730Gfw c425730Gfw2 = briefDraftPreviewHolder.x;
            String str = c425730GfwLIZ.LIZ;
            c425730Gfw2.LIZ = str;
            c425730Gfw2.LIZLLL = c425730GfwLIZ.LIZLLL;
            c425730Gfw2.LJFF = c425730GfwLIZ.LJFF;
            if (!StringExtKt.isNotNullOrEmpty(str) && !briefDraftPreviewHolder.x.LJFF) {
                C425730Gfw c425730GfwLIZIZ = C425720Gfv.LIZIZ(awemeDraft);
                C425730Gfw c425730Gfw3 = briefDraftPreviewHolder.x;
                String str2 = c425730GfwLIZIZ.LIZIZ;
                c425730Gfw3.LIZIZ = str2;
                c425730Gfw3.LJ = c425730GfwLIZIZ.LJ;
                c425730Gfw3.LJI = c425730GfwLIZIZ.LJI;
                if (!StringExtKt.isNotNullOrEmpty(str2) && !briefDraftPreviewHolder.x.LJI) {
                    String strLIZJ = C425720Gfv.LIZJ(awemeDraft);
                    if (strLIZJ != null) {
                        briefDraftPreviewHolder.x.LIZ = strLIZJ;
                    }
                    if (!StringExtKt.isNotNullOrEmpty(briefDraftPreviewHolder.x.LIZ) && (strLIZLLL = C425720Gfv.LIZLLL(awemeDraft)) != null) {
                        briefDraftPreviewHolder.x.LIZIZ = strLIZLLL;
                    }
                }
            }
            RecordConfig.Builder builder = new RecordConfig.Builder();
            builder.shootWay("draft_again");
            builder.creationId(UUID.randomUUID().toString());
            builder.translationType(3);
            builder.shootEnterFrom("draft");
            builder.publishNoLanding(Boxing.boxBoolean(false));
            if (StringExtKt.isNotNullOrEmpty(this.this$0.x.LIZ)) {
                String str3 = this.this$0.x.LIZJ;
                if (str3 != null) {
                    builder.autoUseMusic(str3);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C425730Gfw c425730Gfw4 = this.this$0.x;
                if (c425730Gfw4.LIZLLL) {
                    builder.aiCreationStickerInfo(new AICreationStickerInfo(true, c425730Gfw4.LIZ, null, -1, null, -1, -1, null, false, null, null, null));
                } else {
                    builder.autoUseSticker(c425730Gfw4.LIZ);
                    builder.recordPresetResource(new RecordPresetResource(this.this$0.x.LIZ, null, null, null, null, null, null, null, null, null, null, null));
                }
                String str4 = this.this$0.x.LIZ;
                Intrinsics.checkNotNull(str4);
                linkedHashMap.put("prop_id", str4);
                RecordConfig recordConfigBuild = builder.build();
                recordConfigBuild.setPassThroughMobParams(linkedHashMap);
                Activity activityLIZ = C421590GYg.LIZ(this.$itemView.getContext());
                if (activityLIZ != null) {
                    String str5 = this.this$0.x.LIZ;
                    Intrinsics.checkNotNull(str5);
                    ReshootHelper.LIZJ(activityLIZ, recordConfigBuild, str5);
                }
            } else if (StringExtKt.isNotNullOrEmpty(this.this$0.x.LIZIZ)) {
                Activity activityLIZ2 = C421590GYg.LIZ(this.$itemView.getContext());
                if (activityLIZ2 != null) {
                    String str6 = this.this$0.x.LIZIZ;
                    Intrinsics.checkNotNull(str6);
                    ReshootHelper.LIZ(activityLIZ2, "draft_again", str6, null, null, null);
                }
            } else if (StringExtKt.isNotNullOrEmpty(this.this$0.x.LIZJ)) {
                String str7 = this.this$0.x.LIZJ;
                if (str7 != null) {
                    builder.autoUseMusic(str7);
                }
                RecordConfig recordConfigBuild2 = builder.build();
                Activity activityLIZ3 = C421590GYg.LIZ(this.$itemView.getContext());
                if (activityLIZ3 != null) {
                    ReshootHelper.LIZLLL(activityLIZ3, recordConfigBuild2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

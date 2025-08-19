package com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder;

import X.C19781212Kx;
import X.C425790Gg2;
import X.C739390Ssg;
import X.C765500Tth;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.property.MultiLoraExp;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftToRecordNavigator;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.MusicModel;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.adapter.viewholder.BriefDraftPreviewHolder$reShootLLClickListener$1$1$1$1", f = "BriefDraftPreviewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BriefDraftPreviewHolder$reShootLLClickListener$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $it;
    public final /* synthetic */ View $itemView;
    public int label;
    public final /* synthetic */ BriefDraftPreviewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BriefDraftPreviewHolder$reShootLLClickListener$1$1$1$1(View view, BriefDraftPreviewHolder briefDraftPreviewHolder, AwemeDraft awemeDraft, Continuation<? super BriefDraftPreviewHolder$reShootLLClickListener$1$1$1$1> continuation) {
        super(2, continuation);
        this.$itemView = view;
        this.this$0 = briefDraftPreviewHolder;
        this.$it = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BriefDraftPreviewHolder$reShootLLClickListener$1$1$1$1(this.$itemView, this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Music singleSongMusic;
        boolean z;
        Object obj2;
        String str2;
        MusicModel music;
        MusicModel music2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!MultiLoraExp.LIZ() && C765500Tth.LIZ() == 1349) {
                CreativeStyleToastFactory.LIZJ(this.$itemView.getContext(), C739390Ssg.LIZJ(R.string.__res_0x7f11860a));
                return Unit.INSTANCE;
            }
            AwemeDraft awemeDraftJ2 = this.this$0.j2();
            Music singleSongMergedMusic = null;
            if (awemeDraftJ2 != null && awemeDraftJ2.LLJJIJIL() && !awemeDraftJ2.LLJJIII()) {
                str = "draft_again";
            } else {
                str = null;
            }
            Pair<AVMusic, Integer> pairK2 = this.this$0.k2();
            AVMusic first = pairK2.getFirst();
            int iIntValue = pairK2.getSecond().intValue();
            BriefDraftPreviewHolder briefDraftPreviewHolder = this.this$0;
            String strLLFFF = this.$it.LLFFF();
            briefDraftPreviewHolder.getClass();
            String str3 = "0";
            if (strLLFFF == null || StringsKt__StringsKt.isBlank(strLLFFF) || TextUtils.equals(strLLFFF, "0")) {
                strLLFFF = "";
            }
            Integer numBoxInt = Boxing.boxInt(iIntValue);
            AwemeDraftModel awemeDraftModelLJJIJ = this.$it.LJJIJ();
            if (awemeDraftModelLJJIJ != null && (music2 = awemeDraftModelLJJIJ.getMusic()) != null) {
                singleSongMusic = music2.getSingleSongMusic();
            } else {
                singleSongMusic = null;
            }
            AwemeDraftModel awemeDraftModelLJJIJ2 = this.$it.LJJIJ();
            if (awemeDraftModelLJJIJ2 != null && (music = awemeDraftModelLJJIJ2.getMusic()) != null) {
                singleSongMergedMusic = music.getSingleSongMergedMusic();
            }
            DraftToRecordNavigator draftToRecordNavigator = new DraftToRecordNavigator(first, numBoxInt, strLLFFF, new Pair(singleSongMusic, singleSongMergedMusic), str, 32);
            Context context = this.$itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Pair[] pairArr = new Pair[4];
            if (strLLFFF.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[0] = C425790Gg2.LIZ(obj2, "draft_has_prop");
            if (first != null) {
                str3 = ProfileManager.VERSION;
            }
            pairArr[1] = C425790Gg2.LIZ(str3, "draft_has_music");
            if (C19781212Kx.LIZIZ) {
                str2 = "click_save_draft";
            } else {
                str2 = "personal_homepage";
            }
            pairArr[2] = C425790Gg2.LIZ(str2, "from_draft_box");
            pairArr[3] = C425790Gg2.LIZ("draft", "enter_from");
            draftToRecordNavigator.LIZ(context, MapsKt__MapsKt.mapOf(pairArr));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

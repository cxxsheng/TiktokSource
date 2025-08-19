package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel;

import X.C1299520joR;
import X.C1314450kCW;
import X.C1317600kHb;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.PreviewVideoConfig;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.model.VideoType;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.viewmodel.VideoSelectVM$getCustomTitlesOrNull$2", f = "VideoSelectVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class VideoSelectVM$getCustomTitlesOrNull$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
    public final /* synthetic */ String $currentVideoAid;
    public final /* synthetic */ PreviewVideoConfig $videoConfig;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSelectVM$getCustomTitlesOrNull$2(PreviewVideoConfig previewVideoConfig, String str, Continuation<? super VideoSelectVM$getCustomTitlesOrNull$2> continuation) {
        super(2, continuation);
        this.$videoConfig = previewVideoConfig;
        this.$currentVideoAid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoSelectVM$getCustomTitlesOrNull$2(this.$videoConfig, this.$currentVideoAid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<String, String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C1314450kCW c1314450kCWLIZJ;
        String string;
        String string2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AntiAddictionNoticeComponent.a.getClass();
            C1317600kHb c1317600kHb = AntiAddictionNoticeComponent.i.LIZLLL;
            int i = C1299520joR.LIZ[this.$videoConfig.b.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return null;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                c1314450kCWLIZJ = c1317600kHb.LIZIZ();
            } else {
                c1314450kCWLIZJ = c1317600kHb.LIZJ();
            }
            if (c1314450kCWLIZJ == null) {
                return null;
            }
            String strLIZJ = c1314450kCWLIZJ.LIZJ();
            if (strLIZJ != null) {
                string = StringsKt__StringsKt.trim((CharSequence) strLIZJ).toString();
            } else {
                string = null;
                if (c1314450kCWLIZJ == null) {
                    return null;
                }
            }
            String strLIZIZ = c1314450kCWLIZJ.LIZIZ();
            if (strLIZIZ != null) {
                string2 = StringsKt__StringsKt.trim((CharSequence) strLIZIZ).toString();
            } else {
                string2 = null;
                if (c1314450kCWLIZJ == null) {
                    return null;
                }
            }
            if (string == null || string.length() == 0 || string2 == null || string2.length() == 0) {
                return null;
            }
            if (this.$videoConfig.c == VideoType.OfficialRandom && (Intrinsics.areEqual(c1314450kCWLIZJ.LIZ(), "") || Intrinsics.areEqual(c1314450kCWLIZJ.LIZ(), "0"))) {
                return new Pair(string, string2);
            }
            if (!Intrinsics.areEqual(c1314450kCWLIZJ.LIZ(), this.$currentVideoAid)) {
                return null;
            }
            return new Pair(string, string2);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

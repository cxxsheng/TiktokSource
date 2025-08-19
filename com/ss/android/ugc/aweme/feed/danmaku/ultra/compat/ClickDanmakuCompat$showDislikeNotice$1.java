package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0WOY;
import X.C0WOZ;
import X.C0XAI;
import X.C0XAQ;
import X.C1245604nL;
import X.C829180WXx;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListLandscapePanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListPortraitPanel;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuDislikeUtil;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$showDislikeNotice$1", f = "ClickDanmakuCompat.kt", i = {}, l = {423}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class ClickDanmakuCompat$showDislikeNotice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0XAQ $danmaku;
    public final /* synthetic */ C0XAI $model;
    public final /* synthetic */ String $originShieldRecommend;
    public int label;
    public final /* synthetic */ ClickDanmakuCompat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickDanmakuCompat$showDislikeNotice$1(ClickDanmakuCompat clickDanmakuCompat, C0XAI c0xai, C0XAQ c0xaq, String str, Continuation<? super ClickDanmakuCompat$showDislikeNotice$1> continuation) {
        super(2, continuation);
        this.this$0 = clickDanmakuCompat;
        this.$model = c0xai;
        this.$danmaku = c0xaq;
        this.$originShieldRecommend = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClickDanmakuCompat$showDislikeNotice$1(this.this$0, this.$model, this.$danmaku, this.$originShieldRecommend, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String authorUid;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objLIZ);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZ);
            DanmakuDislikeUtil danmakuDislikeUtil = DanmakuDislikeUtil.LIZ;
            FragmentActivity fragmentActivity = this.this$0.b;
            Aweme aweme = this.$model.getAweme();
            boolean zIsLandScape = this.$model.isLandScape();
            this.label = 1;
            danmakuDislikeUtil.getClass();
            objLIZ = DanmakuDislikeUtil.LIZ(aweme, fragmentActivity, zIsLandScape, this);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        FragmentManager childFragmentManager = null;
        String aid = null;
        if (objLIZ == DanmakuDislikeUtil.DislikeResult.REVOKE) {
            ClickDanmakuCompat clickDanmakuCompat = this.this$0;
            C0XAI c0xai = this.$model;
            C0XAQ c0xaq = this.$danmaku;
            String str = this.$originShieldRecommend;
            clickDanmakuCompat.getClass();
            DanmakuStruct danmakuStruct = c0xaq.LIZJ;
            danmakuStruct.setDislikeType(0);
            clickDanmakuCompat.j.remove(c0xaq.LIZ());
            clickDanmakuCompat.k.remove(c0xaq.getText());
            clickDanmakuCompat.f.invoke(Reflection.getOrCreateKotlinClass(IDanmakuFilterRegister.class), new ALambdaS904S0100000_20(clickDanmakuCompat, 151));
            ClickDanmakuCompat.LJ(c0xai, c0xaq, 0);
            C1245604nL.LIZLLL = str;
            Aweme aweme2 = c0xai.getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            String eventType = c0xai.getEventType();
            Aweme aweme3 = c0xai.getAweme();
            if (aweme3 != null) {
                aid = aweme3.getAid();
            }
            TrackUtils.LIZIZ(authorUid, false, c0xai.isLandScape(), eventType, aid, c0xaq.LIZ(), danmakuStruct.getUserId(), "bubble");
        } else if (objLIZ == DanmakuDislikeUtil.DislikeResult.GO_BLOCKING_WORDS) {
            ClickDanmakuCompat clickDanmakuCompat2 = this.this$0;
            C0XAI c0xai2 = this.$model;
            clickDanmakuCompat2.getClass();
            if (c0xai2.isLandScape()) {
                C0WOZ c0woz = DanmakuBlockingWordsListLandscapePanel.Companion;
                FragmentActivity fragmentActivity2 = clickDanmakuCompat2.b;
                Aweme aweme4 = c0xai2.getAweme();
                String eventType2 = c0xai2.getEventType();
                c0woz.getClass();
                C0WOZ.LIZ(fragmentActivity2, aweme4, eventType2);
            } else {
                Fragment fragmentLJJLIL = c0xai2.LJJLIL();
                if (fragmentLJJLIL != null) {
                    childFragmentManager = fragmentLJJLIL.getChildFragmentManager();
                }
                C0WOY c0woy = DanmakuBlockingWordsListPortraitPanel.Companion;
                Aweme aweme5 = c0xai2.getAweme();
                String eventType3 = c0xai2.getEventType();
                c0woy.getClass();
                C0WOY.LIZ(aweme5, childFragmentManager, eventType3);
            }
            Aweme aweme6 = c0xai2.getAweme();
            if (aweme6 != null) {
                C829180WXx.LIZJ(aweme6, c0xai2.getEventType(), "dislike_dmk_toast", c0xai2.isLandScape());
            }
        }
        return Unit.INSTANCE;
    }
}

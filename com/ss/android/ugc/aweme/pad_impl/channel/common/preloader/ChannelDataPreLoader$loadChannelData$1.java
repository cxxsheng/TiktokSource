package com.ss.android.ugc.aweme.pad_impl.channel.common.preloader;

import X.C10BJ;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData;
import com.ss.android.ugc.aweme.pad_impl.mob.PadMobNetHelperKt;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.common.preloader.ChannelDataPreLoader$loadChannelData$1", f = "ChannelDataPreLoader.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class ChannelDataPreLoader$loadChannelData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $pageKey;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelDataPreLoader$loadChannelData$1(String str, Continuation<? super ChannelDataPreLoader$loadChannelData$1> continuation) {
        super(2, continuation);
        this.$pageKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelDataPreLoader$loadChannelData$1 channelDataPreLoader$loadChannelData$1 = new ChannelDataPreLoader$loadChannelData$1(this.$pageKey, continuation);
        channelDataPreLoader$loadChannelData$1.L$0 = obj;
        return channelDataPreLoader$loadChannelData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.L$0;
                String str = this.$pageKey;
                ChannelDataPreLoader$loadChannelData$1$newData$1 channelDataPreLoader$loadChannelData$1$newData$1 = new ChannelDataPreLoader$loadChannelData$1$newData$1(str, null);
                this.L$0 = obj2;
                this.label = 1;
                obj = PadMobNetHelperKt.LIZ("/aweme/v1/pad/common/tab/", "preload", str, channelDataPreLoader$loadChannelData$1$newData$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C10BJ c10bj = (C10BJ) obj;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("newData=");
            sb.append(c10bj.LIZLLL());
            ALog.i("ChannelDataPreLoader", StringBuilderCache.release(sb));
            if (c10bj.LIZLLL() == 0 && c10bj.LIZ() != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pageKey=");
                sb2.append(this.$pageKey);
                ALog.i("ChannelDataPreLoader", StringBuilderCache.release(sb2));
                ChannelDataPreLoader.LIZIZ.put(this.$pageKey, c10bj);
                Keva repo = Keva.getRepo("channel_data_cache_repo");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("cache_key_");
                sb3.append(this.$pageKey);
                String strRelease = StringBuilderCache.release(sb3);
                Lazy lazy = DataTypeMapToCardData.LIZ;
                repo.storeString(strRelease, DataTypeMapToCardData.LJFF.toJson(c10bj));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.preloader.ChannelDataPreLoader$loadChannelData$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }
}

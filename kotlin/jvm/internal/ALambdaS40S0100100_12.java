package kotlin.jvm.internal;

import X.C05D0;
import X.C0D3B;
import X.C1387700m6f;
import X.C1741550vJO;
import X.C1855030yGQ;
import X.C2201271Ayo;
import X.C501180JeL;
import X.C503940Jin;
import X.C503960Jip;
import X.C518020KDd;
import X.C528780Khl;
import X.C535900KtF;
import X.C540900L3d;
import X.C688270QsQ;
import X.C701330RWe;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.input.effect.ImSocialEffectFetcher;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectPanelData;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansSessionListActivity;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService;
import com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService$startComposer$2$2$1$invoke$$inlined$memoryTrack$1;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetsFetchComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.api.EcAssetListApi$LoadStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.port.BridgeCallback;
import com.ss.android.ugc.aweme.port.EditBridgeCallback;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcState;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerMobUtils;
import com.ss.android.ugc.gamora.recorder.exit.RecordExitScene;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ALambdaS40S0100100_12 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(IMGuessFacialFragment iMGuessFacialFragment, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMGuessFacialFragment;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(AIEmojiComposeActivity aIEmojiComposeActivity, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = aIEmojiComposeActivity;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(ChatRecoverMsgActivity chatRecoverMsgActivity, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = chatRecoverMsgActivity;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(EcAssetsFetchComponent ecAssetsFetchComponent, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = ecAssetsFetchComponent;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(Effect effect, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = effect;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(RecordExitScene recordExitScene, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordExitScene;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS40S0100100_12) kotlin.jvm.internal.ALambdaS40S0100100_12.$t int, block:B:2:0x0000 */
    public ALambdaS40S0100100_12(Function0 function0, Function0<Unit> function02, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function0;
        this.j1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS40S0100100_12) kotlin.jvm.internal.ALambdaS40S0100100_12.$t int, block:B:2:0x0000 */
    public ALambdaS40S0100100_12(Function1 function1, Function1<Object, Unit> function12, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function1;
        this.j1 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS40S0100100_12) kotlin.jvm.internal.ALambdaS40S0100100_12.$t int, block:B:2:0x0000 */
    public ALambdaS40S0100100_12(Function2 function2, Function2<? super Boolean, ? super String, Unit> function22, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = function2;
        this.j1 = function22;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        SearchNiceRequestTools.LIZ(obj, aLambdaS40S0100100_12.j1, (Map) aLambdaS40S0100100_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        ((Function1) aLambdaS40S0100100_12.l0).invoke((BlackAreaDetectResultWrapper) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.cloudAlbumService().getAlbumStatus(aLambdaS40S0100100_12.j1, (Function2) aLambdaS40S0100100_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        final C1741550vJO c1741550vJO = (C1741550vJO) obj;
        final AIEmojiComposeActivity aIEmojiComposeActivity = (AIEmojiComposeActivity) aLambdaS40S0100100_12.l0;
        final long j = aLambdaS40S0100100_12.j1;
        TimonTransmit.android_app_Activity_runOnUiThread(aIEmojiComposeActivity, new Runnable() { // from class: com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity$addAIEmoji$1$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:162:0x0338  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0154  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 863
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity$addAIEmoji$1$1.run():void");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        String name = ((Effect) aLambdaS40S0100100_12.l0).getName();
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS40S0100100_12.j1;
        String message = ((Throwable) obj).getMessage();
        if (message == null) {
            message = "";
        }
        EventHelper.LIZIZ(3, name, null, message, Long.valueOf(jCurrentTimeMillis));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        Throwable th = (Throwable) obj;
        C1855030yGQ.LIZ.LIZ("feed_task", null, new ALambdaS60S0100100_36(aLambdaS40S0100100_12.j1, th, 14), false);
        Function2 function2 = (Function2) aLambdaS40S0100100_12.l0;
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_share_task error, error=");
        sb.append(th.getMessage());
        IMLog.i(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onNavTransient(new ALambdaS40S0100100_12(aLambdaS40S0100100_12.j1, (BridgeCallback) aLambdaS40S0100100_12.l0, 13));
        editCallback.onIntentTransient(new ALambdaS896S0100000_12((BridgeCallback) aLambdaS40S0100100_12.l0, 520));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        IMUser iMUser = (IMUser) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取用户信息耗时:");
        sb.append(System.currentTimeMillis() - aLambdaS40S0100100_12.j1);
        C535900KtF.LIZ("SHARE_ShareHandlerImpl", StringBuilderCache.release(sb));
        Continuation continuation = (Continuation) aLambdaS40S0100100_12.l0;
        Result.m1866constructorimpl(iMUser);
        continuation.resumeWith(iMUser);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        ((Function0) aLambdaS40S0100100_12.l0).invoke();
        Lazy lazy = HashtagStickerMobUtils.LIZ;
        HashtagStickerMobUtils.LIZIZ(0, Long.valueOf(System.currentTimeMillis() - aLambdaS40S0100100_12.j1), 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        VideoPublishEditModel it = (VideoPublishEditModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS40S0100100_12.l0).invoke(it);
        C518020KDd c518020KDd = C518020KDd.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("silentPublish duration : ");
        sb.append((System.currentTimeMillis() - aLambdaS40S0100100_12.j1) / 1000);
        ToolsLogUtil.d(c518020KDd, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS40S0100100_12.j1;
        chatRecoverMsgActivity.getClass();
        ChatRecoverMsgActivity.h4(0, iIntValue, jCurrentTimeMillis, "confirm_delete");
        ((ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0).a4();
        DuxToast.showToast((ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0, "删除失败", R.drawable.__res_0x7f08300d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0;
        long j = aLambdaS40S0100100_12.j1;
        chatRecoverMsgActivity.getClass();
        ChatRecoverMsgActivity.j4(iIntValue, j, "loadMore", false);
        ChatRecoverMsgActivity chatRecoverMsgActivity2 = (ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0;
        C05D0 c05d0 = chatRecoverMsgActivity2.i;
        if (c05d0 != null) {
            c05d0.LLLLLLZ(chatRecoverMsgActivity2.b, true, chatRecoverMsgActivity2.getString(R.string.__res_0x7f11540f));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS40S0100100_12.j1;
        chatRecoverMsgActivity.getClass();
        ChatRecoverMsgActivity.h4(0, iIntValue, jCurrentTimeMillis, "confirm_restore");
        ((ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0).a4();
        DuxToast.showToast((ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0, "恢复失败", R.drawable.__res_0x7f08300d);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        int size;
        List<Conversation> list = (List) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timeCost:");
        sb.append(System.currentTimeMillis() - aLambdaS40S0100100_12.j1);
        sb.append(", size: ");
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        sb.append(size);
        StringBuilderCache.release(sb);
        ((SelfFansSessionListActivity) aLambdaS40S0100100_12.l0).f.clear();
        if (list != null && !list.isEmpty()) {
            SelfFansSessionListActivity selfFansSessionListActivity = (SelfFansSessionListActivity) aLambdaS40S0100100_12.l0;
            for (Conversation conversation : list) {
                selfFansSessionListActivity.f.put(conversation.getConversationId(), conversation);
            }
            ((SelfFansSessionListActivity) aLambdaS40S0100100_12.l0).X3();
        } else {
            SelfFansSessionListActivity selfFansSessionListActivity2 = (SelfFansSessionListActivity) aLambdaS40S0100100_12.l0;
            selfFansSessionListActivity2._$_findCachedViewById(R.id.hm7).setVisibility(0);
            selfFansSessionListActivity2._$_findCachedViewById(R.id.xqs).setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        EditBridgeCallback editCallback;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MemoriesComposerBridgeService] nav edit has past:");
        sb.append(System.currentTimeMillis() - aLambdaS40S0100100_12.j1);
        C1387700m6f.LJI(StringBuilderCache.release(sb));
        BridgeCallback bridgeCallback = (BridgeCallback) aLambdaS40S0100100_12.l0;
        if (bridgeCallback != null && (editCallback = bridgeCallback.getEditCallback()) != null) {
            editCallback.onNavEditAction(zBooleanValue);
        }
        MemoriesComposerBridgeService.LIZIZ.setEditCallback(null);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesComposerBridgeService$startComposer$2$2$1$invoke$$inlined$memoryTrack$1("navi_edit", System.currentTimeMillis() - aLambdaS40S0100100_12.j1, null, (BridgeCallback) aLambdaS40S0100100_12.l0), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Job job = ((EcAssetsFetchComponent) aLambdaS40S0100100_12.l0).i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        EcAssetsFetchComponent ecAssetsFetchComponent = (EcAssetsFetchComponent) aLambdaS40S0100100_12.l0;
        long j = aLambdaS40S0100100_12.j1;
        ecAssetsFetchComponent.getClass();
        EcMob.LIZIZ(System.currentTimeMillis() - j, 1, String.valueOf(ecAssetsFetchComponent.s0().LIZIZ), it);
        EcAssetsFetchComponent ecAssetsFetchComponent2 = (EcAssetsFetchComponent) aLambdaS40S0100100_12.l0;
        ecAssetsFetchComponent2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(EcAssetsFetchComponent.p);
        sb.append(" [fetchAssets:] failed msg : ");
        sb.append(it.getMessage());
        sb.append(" trace : ");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(it);
        sb.append(Unit.INSTANCE);
        sb.append(' ');
        C501180JeL.LIZIZ(StringBuilderCache.release(sb));
        ecAssetsFetchComponent2.t0(EcAssetListApi$LoadStatus.FAILED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EcAssetsFetchComponent ecAssetsFetchComponent = (EcAssetsFetchComponent) aLambdaS40S0100100_12.l0;
        long j = aLambdaS40S0100100_12.j1;
        ecAssetsFetchComponent.getClass();
        EcMob.LIZIZ(System.currentTimeMillis() - j, 2, String.valueOf(ecAssetsFetchComponent.s0().LIZIZ), it);
        EcAssetsFetchComponent ecAssetsFetchComponent2 = (EcAssetsFetchComponent) aLambdaS40S0100100_12.l0;
        ecAssetsFetchComponent2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(EcAssetsFetchComponent.p);
        sb.append(" [loadMore:] failed msg : ");
        sb.append(it.getMessage());
        sb.append(" trace : ");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(it);
        sb.append(Unit.INSTANCE);
        C501180JeL.LIZIZ(StringBuilderCache.release(sb));
        ecAssetsFetchComponent2.t0(EcAssetListApi$LoadStatus.LOADING_MORE_FAILED);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initData, duration: ");
        sb.append(System.currentTimeMillis() - aLambdaS40S0100100_12.j1);
        sb.append(", dataMap = ");
        sb.append((Map) obj);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS40S0100100_12.l0;
        iMGuessFacialFragment.P2 = 1;
        iMGuessFacialFragment.UV(1);
        ((IMGuessFacialFragment) aLambdaS40S0100100_12.l0).j.setValue(Boolean.TRUE);
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
        C2201271Ayo.LIZJ("exercise_data_ready", "before_answering", "success", null, null, Long.valueOf(System.currentTimeMillis() - aLambdaS40S0100100_12.j1), 24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        AVMusic aVMusic = (AVMusic) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoriesThemeVideoServiceImpl download music success, cost:");
        sb.append(jCurrentTimeMillis - aLambdaS40S0100100_12.j1);
        C1387700m6f.LJI(StringBuilderCache.release(sb));
        if (((CancellableContinuation) aLambdaS40S0100100_12.l0).isActive() && !((CancellableContinuation) aLambdaS40S0100100_12.l0).isCancelled() && !((CancellableContinuation) aLambdaS40S0100100_12.l0).isCompleted()) {
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS40S0100100_12.l0;
            Result.m1866constructorimpl(aVMusic);
            cancellableContinuation.resumeWith(aVMusic);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        Throwable th = (Throwable) obj;
        Intrinsics.checkNotNull(th);
        C1387700m6f.LJFF(th);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoriesThemeVideoServiceImpl download music failed, cost:");
        sb.append(jCurrentTimeMillis - aLambdaS40S0100100_12.j1);
        C1387700m6f.LJI(StringBuilderCache.release(sb));
        if (((CancellableContinuation) aLambdaS40S0100100_12.l0).isActive() && !((CancellableContinuation) aLambdaS40S0100100_12.l0).isCancelled() && !((CancellableContinuation) aLambdaS40S0100100_12.l0).isCompleted()) {
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS40S0100100_12.l0;
            Result.m1866constructorimpl(null);
            cancellableContinuation.resumeWith(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aLambdaS40S0100100_12.l0;
        long j = aLambdaS40S0100100_12.j1;
        chatRecoverMsgActivity.n = true;
        RecyclerView recyclerView = chatRecoverMsgActivity.b;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        ConstraintLayout constraintLayout = chatRecoverMsgActivity.l;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = chatRecoverMsgActivity.f;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        C05D0 c05d0 = chatRecoverMsgActivity.i;
        if (c05d0 != null) {
            c05d0.setShowFooter(false);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = chatRecoverMsgActivity.r;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(8);
        }
        ChatRecoverMsgActivity.j4(iIntValue, j, "init", false);
        chatRecoverMsgActivity.k4(false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        C540900L3d result = (C540900L3d) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        Job job = ((EcAssetsFetchComponent) aLambdaS40S0100100_12.l0).i;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        EcAssetsFetchComponent ecAssetsFetchComponent = (EcAssetsFetchComponent) aLambdaS40S0100100_12.l0;
        long j = aLambdaS40S0100100_12.j1;
        ecAssetsFetchComponent.getClass();
        String strValueOf = String.valueOf(ecAssetsFetchComponent.s0().LIZIZ);
        EcMob.LIZJ(result.LIZ.size(), 1, System.currentTimeMillis() - j, strValueOf);
        EcAssetsFetchComponent ecAssetsFetchComponent2 = (EcAssetsFetchComponent) aLambdaS40S0100100_12.l0;
        ecAssetsFetchComponent2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        String str = EcAssetsFetchComponent.p;
        sb.append(str);
        sb.append(" [fetchAssets:] success hasMore : ");
        sb.append(result.LIZIZ);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" [fetchAssets:] success nextCursor : ");
        sb2.append(result.LIZJ);
        C501180JeL.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(" [fetchAssets:] success assetList : ");
        sb3.append(result.LIZ);
        C501180JeL.LIZ(StringBuilderCache.release(sb3));
        ecAssetsFetchComponent2.f = result.LIZIZ;
        ecAssetsFetchComponent2.g = result.LIZJ;
        ArrayList<C528780Khl> arrayList = result.LIZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            ecAssetsFetchComponent2.u0(result);
            ecAssetsFetchComponent2.t0(EcAssetListApi$LoadStatus.SUCCESS);
            ecAssetsFetchComponent2.j.LJI(result);
        } else {
            ecAssetsFetchComponent2.t0(EcAssetListApi$LoadStatus.EMPTY);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        C540900L3d result = (C540900L3d) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        EcAssetsFetchComponent ecAssetsFetchComponent = (EcAssetsFetchComponent) aLambdaS40S0100100_12.l0;
        long j = aLambdaS40S0100100_12.j1;
        ecAssetsFetchComponent.getClass();
        String strValueOf = String.valueOf(ecAssetsFetchComponent.s0().LIZIZ);
        EcMob.LIZJ(result.LIZ.size(), 2, System.currentTimeMillis() - j, strValueOf);
        EcAssetsFetchComponent ecAssetsFetchComponent2 = (EcAssetsFetchComponent) aLambdaS40S0100100_12.l0;
        ecAssetsFetchComponent2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        String str = EcAssetsFetchComponent.p;
        sb.append(str);
        sb.append(" [loadMore:] success hasMore : ");
        sb.append(result.LIZIZ);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" [loadMore:] success nextCursor : ");
        sb2.append(result.LIZJ);
        C501180JeL.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append(" [loadMore:] success assetList : ");
        sb3.append(result.LIZ);
        C501180JeL.LIZ(StringBuilderCache.release(sb3));
        ecAssetsFetchComponent2.f = result.LIZIZ;
        ecAssetsFetchComponent2.g = result.LIZJ;
        ArrayList<C528780Khl> arrayList = result.LIZ;
        if (arrayList != null && !arrayList.isEmpty()) {
            ecAssetsFetchComponent2.u0(result);
            ecAssetsFetchComponent2.t0(EcAssetListApi$LoadStatus.LOADING_MORE_SUCCESS);
            ecAssetsFetchComponent2.k.LJI(result);
        } else {
            ecAssetsFetchComponent2.t0(EcAssetListApi$LoadStatus.LOADING_MORE_EMPTY);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_method", "click_button");
        creativeMobEvent.appendParam("shoot_way", ((RecordExitScene) aLambdaS40S0100100_12.l0).e.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("prop_panel_open", ((RecordExitScene) aLambdaS40S0100100_12.l0).f.invoke().booleanValue() ? 1 : 0);
        creativeMobEvent.appendParam("close_shoot_interval_ms", System.currentTimeMillis() - aLambdaS40S0100100_12.j1);
        creativeMobEvent.appendParam("publish_cnt", ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().getPublishTaskSize());
        MobUtilsKt.LJJJ(creativeMobEvent, ((RecordExitScene) aLambdaS40S0100100_12.l0).e);
        if (C701330RWe.LJJJJI(((RecordExitScene) aLambdaS40S0100100_12.l0).e)) {
            creativeMobEvent.appendParam("enter_from", C688270QsQ.LIZ);
            creativeMobEvent.appendParam("enter_method", C688270QsQ.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010d A[PHI: r5
      0x010d: PHI (r5v1 X.0KVA) = (r5v0 X.0KVA), (r5v6 X.0KVA) binds: [B:31:0x0109, B:12:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112 A[PHI: r4 r5
      0x0112: PHI (r4v3 X.0KVA) = (r4v2 X.0KVA), (r4v6 X.0KVA) binds: [B:34:0x010e, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0112: PHI (r5v2 X.0KVA) = (r5v1 X.0KVA), (r5v5 X.0KVA) binds: [B:34:0x010e, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS40S0100100_12 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS40S0100100_12.invoke$1(kotlin.jvm.internal.ALambdaS40S0100100_12, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS40S0100100_12 aLambdaS40S0100100_12, Object obj) {
        CategoryEffectModel categoryEffects;
        List<Effect> effects;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchSocialEffectList end cost ");
        sb.append(System.currentTimeMillis() - aLambdaS40S0100100_12.j1);
        sb.append(' ');
        sb.append(it);
        String strRelease = StringBuilderCache.release(sb);
        UrlModel urlModel = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        Lazy lazy = ImSocialEffectFetcher.LIZ;
        CategoryPageModel categoryPageModel = (CategoryPageModel) it.getFirst();
        boolean zBooleanValue = ((Boolean) it.getSecond()).booleanValue();
        ArrayList arrayList = new ArrayList();
        if (categoryPageModel != null && (categoryEffects = categoryPageModel.getCategoryEffects()) != null && (effects = categoryEffects.getEffects()) != null) {
            for (Effect effect : effects) {
                urlModel = null;
                C503960Jip c503960Jip = new C503960Jip(null, null, null, null, null, null, null, null, null, null, null);
                c503960Jip.LJIIJJI(effect.getEffectId());
                c503960Jip.LJIIL(effect.getName());
                try {
                    C0D3B c0d3b = (C0D3B) GsonUtil.fromJson(effect.getExtra(), C0D3B.class);
                    IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("extraData parse extra ");
                    sb2.append(c0d3b);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("imEffectStruct cover_video_uri ");
                    sb3.append(c0d3b.LIZIZ());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("imEffectStruct name ");
                    sb4.append(effect.getName());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb4), null);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("imEffectStruct iconUrl ");
                    sb5.append(effect.getIconUrl().getUrlList());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("imEffectStruct fileUrl ");
                    sb6.append(effect.getFileUrl().getUrlList());
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb6), null);
                    List<String> url_prefix = categoryPageModel.getUrl_prefix();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(url_prefix, 10));
                    for (String str : url_prefix) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(str);
                        sb7.append(c0d3b.LIZIZ());
                        arrayList2.add(StringBuilderCache.release(sb7));
                    }
                    UrlModel urlModel2 = new UrlModel();
                    urlModel2.setUrlList(arrayList2);
                    c503960Jip.LJIILIIL(urlModel2);
                    List<String> url_prefix2 = categoryPageModel.getUrl_prefix();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(url_prefix2, 10));
                    for (String str2 : url_prefix2) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(str2);
                        sb8.append(c0d3b.LIZ());
                        arrayList3.add(StringBuilderCache.release(sb8));
                    }
                    UrlModel urlModel3 = new UrlModel();
                    urlModel3.setUrlList(arrayList3);
                    c503960Jip.LJIIIZ(urlModel3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.ef.ImSocialEffectFetcher", "prd", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag3 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("extraData parse error ");
                    sb9.append(e);
                    sb9.append(" extra ");
                    sb9.append(effect.getExtra());
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb9), null);
                }
                try {
                    c503960Jip.LJIIJ(((C503940Jin) GsonUtil.fromJson(effect.getSdkExtra(), C503940Jin.class)).LIZ());
                    IMModuleTag iMModuleTag4 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("sdkExtra effectExtraInfo ");
                    sb10.append(c503960Jip.LIZJ());
                    IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb10), null);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.inp.ef.ImSocialEffectFetcher", "prd", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag5 = IMModuleTag.IM_MEDIA;
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("sdkExtra parse error ");
                    sb11.append(e2);
                    sb11.append(" sdkExtra ");
                    sb11.append(effect.getSdkExtra());
                    IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb11), null);
                }
                arrayList.add(c503960Jip);
            }
        }
        ((Function1) aLambdaS40S0100100_12.l0).invoke(new EffectPanelData(arrayList, ImSocialEffectFetcher.LIZJ().LJIIJJI(), urlModel, Boolean.valueOf(!zBooleanValue)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50462723) kotlin.jvm.internal.ALambdaS40S0100100_12.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50462725) kotlin.jvm.internal.ALambdaS40S0100100_12.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS40S0100100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS40S0100100_12(long j, long j2, Function1<? super BlackAreaDetectResultWrapper, Unit> function1) {
        long j3;
        Object obj;
        lambda.$t = function1;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(long j, IMGuessFacialFragment iMGuessFacialFragment, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = iMGuessFacialFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50593795) kotlin.jvm.internal.ALambdaS40S0100100_12.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50593797) kotlin.jvm.internal.ALambdaS40S0100100_12.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS40S0100100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS40S0100100_12(long j, long j2, Continuation<? super IMUser> continuation) {
        long j3;
        Object obj;
        lambda.$t = continuation;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50659331) kotlin.jvm.internal.ALambdaS40S0100100_12.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50659333) kotlin.jvm.internal.ALambdaS40S0100100_12.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS40S0100100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS40S0100100_12(long j, long j2, CancellableContinuation<? super AVMusic> cancellableContinuation) {
        long j3;
        Object obj;
        lambda.$t = cancellableContinuation;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50724867) kotlin.jvm.internal.ALambdaS40S0100100_12.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50724869) kotlin.jvm.internal.ALambdaS40S0100100_12.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS40S0100100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS40S0100100_12(long j, long j2, Map<String, String> map) {
        long j3;
        Object obj;
        lambda.$t = map;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(long j, SelfFansSessionListActivity selfFansSessionListActivity, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = selfFansSessionListActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0100100_12(long j, BridgeCallback bridgeCallback, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = bridgeCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50921475) kotlin.jvm.internal.ALambdaS40S0100100_12.j1 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS40S0100100_12) (LINE:50921477) kotlin.jvm.internal.ALambdaS40S0100100_12.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS40S0100100_12, kotlin.jvm.internal.Lambda] */
    public ALambdaS40S0100100_12(long j, long j2, Function2<? super String, ? super EcState, Unit> function2) {
        long j3;
        Object obj;
        lambda.$t = function2;
        lambda.j1 = j3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }
}

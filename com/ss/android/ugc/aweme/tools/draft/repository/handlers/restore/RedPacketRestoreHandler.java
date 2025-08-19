package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0GFS;
import X.C1DRD;
import X.C1G59;
import X.C2039107s2;
import X.C2039207s3;
import X.C2268221DjV;
import X.C416000GCt;
import X.C419040GOl;
import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import X.InterfaceC427000Ghz;
import X.InterfaceC679930Qey;
import Y.ACListenerS101S0300000_9;
import Y.ACListenerS244S0200000_9;
import Y.AConsumerS97S0100000_9;
import Y.ADListenerS701S0100000_9;
import Y.AOSubscribeS762S0100000_9;
import android.content.Context;
import android.content.res.Resources;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketApi;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper;
import com.ss.android.ugc.aweme.shortvideo.tc21.def.RedPacketDetailStatus;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.utils.SimpleRpDraftHelper;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS171S0400000_9;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class RedPacketRestoreHandler implements InterfaceC426510GhC {
    public static final /* synthetic */ int LIZJ = 0;
    public Context LIZ;
    public InterfaceC679930Qey LIZIZ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    public final void LJ() {
        InterfaceC679930Qey interfaceC679930Qey = this.LIZIZ;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(final C426490GhA params) throws Throwable {
        Intrinsics.checkNotNullParameter(params, "params");
        Object objBlockingGet = Single.create(new SingleOnSubscribe() { // from class: X.0GUR
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> emitter) throws Resources.NotFoundException {
                boolean zIsMicroGameSwitchOn;
                String redPacketId;
                String strLIZJ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final RedPacketRestoreHandler redPacketRestoreHandler = this.LIZ;
                final C426490GhA params2 = params;
                redPacketRestoreHandler.getClass();
                Intrinsics.checkNotNullParameter(params2, "params");
                final AwemeDraft awemeDraft = params2.LIZ;
                final Context context = params2.LIZJ.get();
                if (context == null) {
                    emitter.onSuccess(C429090GlM.LJI);
                    return;
                }
                redPacketRestoreHandler.LIZ = context;
                if (!C0GUS.LIZ(awemeDraft)) {
                    emitter.onSuccess(C429090GlM.LJI);
                    return;
                }
                if (!RedPacketSettings.LIZ().getEnable()) {
                    if (awemeDraft.LLILLL()) {
                        strLIZJ = C426770Ghc.LIZ(R.string.__res_0x7f1138ce);
                    } else {
                        strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f1138cf);
                    }
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZ = strLIZJ;
                    c1drd.LIZIZ(context.getString(R.string.__res_0x7f1138bc), new ACListenerS101S0300000_9(awemeDraft, redPacketRestoreHandler, emitter, 5));
                    CreativeStyleDialogFactory.LIZ(context, 1502, c1drd).show();
                    return;
                }
                if (awemeDraft.LLILLL()) {
                    SimpleRpDraftHelper.LIZ(context, awemeDraft, new ALambdaS171S0400000_9(context, (Context) redPacketRestoreHandler, (RedPacketRestoreHandler) awemeDraft, (AwemeDraft) emitter, (SingleEmitter<C429090GlM>) 4), new ALambdaS482S0200000_9(redPacketRestoreHandler, (RedPacketRestoreHandler) emitter, (SingleEmitter<C429090GlM>) 154));
                    return;
                }
                params2.LJ.put("red_packet_overdue", Boolean.FALSE);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                RedPacketApi.Companion companion = RedPacketApi.LIZ;
                RedPacketInfo redPacketInfoLJLLILLLL = awemeDraft.LJLLILLLL();
                if (redPacketInfoLJLLILLLL != null) {
                    zIsMicroGameSwitchOn = redPacketInfoLJLLILLLL.isMicroGameSwitchOn();
                } else {
                    zIsMicroGameSwitchOn = false;
                }
                RedPacketInfo redPacketInfoLJLLILLLL2 = awemeDraft.LJLLILLLL();
                if (redPacketInfoLJLLILLLL2 != null) {
                    redPacketId = redPacketInfoLJLLILLLL2.getRedPacketId();
                } else {
                    redPacketId = null;
                }
                Function1<C2039207s3, Unit> function1 = new Function1<C2039207s3, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler$processRedPacket$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C2039207s3 c2039207s3) {
                        C2039107s2 c2039107s2LIZ;
                        C2039207s3 c2039207s32 = c2039207s3;
                        if (c2039207s32 != null) {
                            c2039107s2LIZ = c2039207s32.LIZ();
                        } else {
                            c2039107s2LIZ = null;
                        }
                        if (c2039107s2LIZ == null) {
                            C1G59.LIZJ(C0GFS.LIZIZ, "tc21 draft getRedPacketPayStatus error");
                            redPacketRestoreHandler.LJFF(context, awemeDraft, emitter);
                            RedPacketMonitorHelper.LIZ(0, Integer.valueOf(BuildConfig.VERSION_CODE), "data = null");
                        } else {
                            C2039107s2 c2039107s2LIZ2 = c2039207s32.LIZ();
                            Intrinsics.checkNotNull(c2039107s2LIZ2);
                            int iLIZIZ = c2039107s2LIZ2.LIZIZ();
                            C0GFS c0gfs = C0GFS.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tc21 draft getRedPacketPayStatus, status=");
                            sb.append(iLIZIZ);
                            C1G59.LIZJ(c0gfs, StringBuilderCache.release(sb));
                            if (RedPacketDetailStatus.RP_SEND_SUCCESS.getValue() == iLIZIZ) {
                                RedPacketInfo redPacketInfoLJLLILLLL3 = awemeDraft.LJLLILLLL();
                                if (redPacketInfoLJLLILLLL3 != null) {
                                    redPacketInfoLJLLILLLL3.setRedPacketHasPaid(true);
                                }
                                emitter.onSuccess(C429090GlM.LJI);
                            } else if (RedPacketDetailStatus.RP_OVERDUE.getValue() == iLIZIZ) {
                                params2.LJ.put("red_packet_overdue", Boolean.TRUE);
                                RedPacketInfo redPacketInfoLJLLILLLL4 = awemeDraft.LJLLILLLL();
                                if (redPacketInfoLJLLILLLL4 != null) {
                                    redPacketInfoLJLLILLLL4.setRedPacketHasPaid(false);
                                }
                                Context context2 = context;
                                C1DRD c1drd2 = new C1DRD();
                                Context context3 = context;
                                AwemeDraft awemeDraft2 = awemeDraft;
                                RedPacketRestoreHandler redPacketRestoreHandler2 = redPacketRestoreHandler;
                                SingleEmitter<C429090GlM> singleEmitter = emitter;
                                c1drd2.LIZ.LIZ = context3.getString(R.string.__res_0x7f1138cd);
                                c1drd2.LIZIZ(context3.getString(R.string.__res_0x7f1138bc), new ACListenerS101S0300000_9(awemeDraft2, redPacketRestoreHandler2, singleEmitter, 4));
                                c1drd2.LIZ.LJIJJ = new ADListenerS701S0100000_9(singleEmitter, 1);
                                CreativeStyleDialogFactory.LIZ(context2, 1502, c1drd2).show();
                            } else {
                                RedPacketInfo redPacketInfoLJLLILLLL5 = awemeDraft.LJLLILLLL();
                                if (redPacketInfoLJLLILLLL5 != null) {
                                    redPacketInfoLJLLILLLL5.setRedPacketHasPaid(false);
                                }
                                redPacketRestoreHandler.LJFF(context, awemeDraft, emitter);
                            }
                            RedPacketMonitorHelper.LIZIZ(0, System.currentTimeMillis() - jCurrentTimeMillis, Integer.valueOf(iLIZIZ));
                        }
                        return Unit.INSTANCE;
                    }
                };
                ALambdaS89S0400000_9 aLambdaS89S0400000_9 = new ALambdaS89S0400000_9(redPacketRestoreHandler, (RedPacketRestoreHandler) context, (Context) awemeDraft, (AwemeDraft) emitter, (SingleEmitter<C429090GlM>) 15);
                companion.getClass();
                RedPacketApi.Companion.LIZ(redPacketId, 0, zIsMicroGameSwitchOn, function1, aLambdaS89S0400000_9);
            }
        }).subscribeOn(AndroidSchedulers.mainThread()).blockingGet();
        Intrinsics.checkNotNullExpressionValue(objBlockingGet, "blockingGet(...)");
        return (C429090GlM) objBlockingGet;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA c426490GhA, Function1<? super Integer, Unit> function1) {
        C419040GOl.LIZ(c426490GhA, function1);
        return C429090GlM.LJI;
    }

    public final void LJI(AwemeDraft awemeDraft, SingleEmitter<C429090GlM> singleEmitter) {
        LJ();
        Context context = this.LIZ;
        if (context != null) {
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1526, new CreativeStyleProgressBuilder());
            interfaceC679930QeyLIZ.show();
            this.LIZIZ = interfaceC679930QeyLIZ;
        }
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        if (!C416000GCt.LIZ()) {
            Observable.create(new AOSubscribeS762S0100000_9(awemeDraft, 13)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS232S0300000_9(this, (RedPacketRestoreHandler) draftServiceOld, (InterfaceC427000Ghz) singleEmitter, (SingleEmitter<C429090GlM>) 60), 82), new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9(this, (RedPacketRestoreHandler) singleEmitter, (SingleEmitter<C429090GlM>) 155), 82));
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new RedPacketRestoreHandler$updateDraft$2(awemeDraft, this, draftServiceOld, singleEmitter, null), 2, null);
        }
    }

    public final void LJFF(Context context, AwemeDraft awemeDraft, SingleEmitter<C429090GlM> singleEmitter) {
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZ = "请求异常，请重试。继续操作现金红包将被清除，红包金额将在24小时内发起退款";
        c1drd.LIZIZ("继续", new ACListenerS101S0300000_9(awemeDraft, this, singleEmitter, 3));
        c1drd.LIZ("取消", new ACListenerS244S0200000_9(this, singleEmitter, 3));
        CreativeStyleDialogFactory.LIZ(context, 1501, c1drd).show();
    }
}

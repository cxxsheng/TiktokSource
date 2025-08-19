package kotlin.jvm.internal;

import X.C0A26;
import X.C0R93;
import X.C1776250wDM;
import X.C1G59;
import X.C2268221DjV;
import X.C416000GCt;
import X.C416280GDv;
import X.C416290GDw;
import X.C500380Jd3;
import X.C756580TfJ;
import X.InterfaceC427000Ghz;
import Y.AConsumerS97S0100000_9;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.tc21.api.RedPacketMonitorHelper;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.wavepublish.RedPacketSendTask;
import com.ss.android.ugc.aweme.wavepublish.RedPacketSendTask$updateDraftRpId$1;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniRedPacketSendTask;
import com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniRedPacketSendTask$updateDraftRpId$2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.RedPacketModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public class ALambdaS2S0400100_9 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0400100_9 aLambdaS2S0400100_9, Object obj) {
        final String strLJJIJIIJI;
        C416290GDw response = (C416290GDw) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C416280GDv c416280GDvLIZ = response.LIZ();
        final String strLIZ = null;
        if (c416280GDvLIZ != null) {
            strLIZ = c416280GDvLIZ.LIZ();
        }
        ((RedPacketInfo) aLambdaS2S0400100_9.l2).setRedPacketId(strLIZ);
        if (strLIZ != null && strLIZ.length() != 0) {
            RedPacketSendTask redPacketSendTask = (RedPacketSendTask) aLambdaS2S0400100_9.l3;
            AwemeDraft draft = ((PublishModel) aLambdaS2S0400100_9.l1).getDraft();
            final String redPacketOrderId = ((RedPacketInfo) aLambdaS2S0400100_9.l2).getRedPacketOrderId();
            ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9((C0R93) aLambdaS2S0400100_9.l0, 498);
            redPacketSendTask.getClass();
            if (draft != null && (strLJJIJIIJI = draft.LJJIJIIJI()) != null && strLJJIJIIJI.length() != 0) {
                RedPacketInfo redPacketInfoLJLLILLLL = draft.LJLLILLLL();
                if (redPacketInfoLJLLILLLL != null) {
                    redPacketInfoLJLLILLLL.setRedPacketId(strLIZ);
                }
                if (!C416000GCt.LIZ()) {
                    C2268221DjV.LIZ().LJJIIZ();
                    final DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                    Observable.create(new ObservableOnSubscribe() { // from class: X.0GCs
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<AwemeDraft> emitter) {
                            RedPacketInfo redPacketInfoLJLLILLLL2;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            AwemeDraft awemeDraftQueryDraft = draftServiceOld.queryDraft(strLJJIJIIJI);
                            if (awemeDraftQueryDraft != null) {
                                String str = strLIZ;
                                String str2 = redPacketOrderId;
                                RedPacketInfo redPacketInfoLJLLILLLL3 = awemeDraftQueryDraft.LJLLILLLL();
                                if (redPacketInfoLJLLILLLL3 != null) {
                                    redPacketInfoLJLLILLLL3.setRedPacketId(str);
                                }
                                if (str2 != null && (redPacketInfoLJLLILLLL2 = awemeDraftQueryDraft.LJLLILLLL()) != null) {
                                    redPacketInfoLJLLILLLL2.setRedPacketOrderId(str2);
                                }
                                C2268221DjV.LIZ().LJJIIZ();
                                DraftServiceOld.LIZ.LJ(DraftSaveFrom.REDPAKAGE.getUniqueCode(), null, awemeDraftQueryDraft);
                                emitter.onNext(awemeDraftQueryDraft);
                            } else {
                                emitter.tryOnError(new Throwable("no draft"));
                            }
                            emitter.onComplete();
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9((InterfaceC427000Ghz) draftServiceOld, (InterfaceC427000Ghz) aLambdaS840S0100000_9, (Function0<Unit>) 259), 100), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(aLambdaS840S0100000_9, (Function0<Unit>) 1027), 100));
                } else {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new RedPacketSendTask$updateDraftRpId$1(strLJJIJIIJI, strLIZ, redPacketOrderId, aLambdaS840S0100000_9, null), 2, null);
                }
            } else {
                aLambdaS840S0100000_9.invoke();
            }
            RedPacketMonitorHelper.LJFF(System.currentTimeMillis() - aLambdaS2S0400100_9.j4);
        } else {
            ((C0R93) aLambdaS2S0400100_9.l0).LIZJ(-100, new Throwable("params invalid"));
            RedPacketMonitorHelper.LJ(Integer.valueOf(BuildConfig.VERSION_CODE), "rpId = null");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0400100_9 aLambdaS2S0400100_9, Object obj) {
        final String strLIZ;
        RedPacketInfo redPacketInfo;
        C416290GDw response = (C416290GDw) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        C416280GDv c416280GDvLIZ = response.LIZ();
        if (c416280GDvLIZ != null) {
            strLIZ = c416280GDvLIZ.LIZ();
        } else {
            strLIZ = null;
        }
        ((RedPacketInfo) aLambdaS2S0400100_9.l2).setRedPacketId(strLIZ);
        if (strLIZ != null && strLIZ.length() != 0) {
            InfiniRedPacketSendTask infiniRedPacketSendTask = (InfiniRedPacketSendTask) aLambdaS2S0400100_9.l3;
            final CreationData creationData = (CreationData) aLambdaS2S0400100_9.l0;
            final String redPacketOrderId = ((RedPacketInfo) aLambdaS2S0400100_9.l2).getRedPacketOrderId();
            final ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9((C0R93) aLambdaS2S0400100_9.l1, 499);
            infiniRedPacketSendTask.getClass();
            if (creationData == null) {
                aLambdaS840S0100000_9.invoke();
            } else {
                RedPacketInfo redPacketInfo2 = creationData.getRedPacketModel().getRedPacketInfo();
                if (redPacketInfo2 != null) {
                    redPacketInfo2.setRedPacketId(strLIZ);
                }
                if (redPacketOrderId != null && (redPacketInfo = creationData.getRedPacketModel().getRedPacketInfo()) != null) {
                    redPacketInfo.setRedPacketOrderId(redPacketOrderId);
                }
                if (!C416000GCt.LIZ()) {
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                    C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniRedPacketSendTask$updateDraftRpId$3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RedPacketModel redPacket;
                            RedPacketInfo redPacketInfo3;
                            RedPacketInfo redPacketInfo4;
                            C2268221DjV.LIZ().LJJIIZ();
                            DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                            String creationId = creationData.getEditContextModel().getCreationId();
                            if (creationId == null) {
                                creationId = C500380Jd3.LIZ();
                            }
                            AwemeDraft awemeDraftQueryDraft = draftServiceOld2.queryDraft(creationId);
                            if (awemeDraftQueryDraft != null) {
                                RedPacketModel redPacket2 = awemeDraftQueryDraft.LJJIJ().getRedPacket();
                                if (redPacket2 != null && (redPacketInfo4 = redPacket2.getRedPacketInfo()) != null) {
                                    redPacketInfo4.setRedPacketId(strLIZ);
                                }
                                String str = redPacketOrderId;
                                if (str != null && (redPacket = awemeDraftQueryDraft.LJJIJ().getRedPacket()) != null && (redPacketInfo3 = redPacket.getRedPacketInfo()) != null) {
                                    redPacketInfo3.setRedPacketOrderId(str);
                                }
                                C2268221DjV.LIZ().LJJIIZ();
                                if (draftServiceOld2.LJ(DraftSaveFrom.REDPAKAGE.getUniqueCode(), null, awemeDraftQueryDraft)) {
                                    C1G59.LJII(C1776250wDM.LIZIZ, "InfiniRedPacketSendTask", "updateDraftRpInfo success");
                                } else {
                                    C1G59.LJII(C1776250wDM.LIZIZ, "InfiniRedPacketSendTask", "updateDraftRpInfo error");
                                }
                            }
                            ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(aLambdaS840S0100000_9, (Function0<? extends ArrayList<C0A26>>) LivePhotoEditExperiments.DEFAULT));
                        }
                    });
                } else {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfiniRedPacketSendTask$updateDraftRpId$2(creationData, strLIZ, redPacketOrderId, aLambdaS840S0100000_9, null), 2, null);
                }
            }
            RedPacketMonitorHelper.LJFF(System.currentTimeMillis() - aLambdaS2S0400100_9.j4);
        } else {
            ((C0R93) aLambdaS2S0400100_9.l1).LIZJ(-100, new Throwable("params invalid"));
            RedPacketMonitorHelper.LJ(Integer.valueOf(BuildConfig.VERSION_CODE), "rpId = null");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0400100_9(RedPacketInfo redPacketInfo, InfiniRedPacketSendTask infiniRedPacketSendTask, CreationData creationData, long j, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.l2 = redPacketInfo;
        this.l3 = infiniRedPacketSendTask;
        this.l0 = creationData;
        this.j4 = j;
        this.l1 = c0r93;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S0400100_9(RedPacketInfo redPacketInfo, RedPacketSendTask redPacketSendTask, PublishModel publishModel, long j, C0R93 c0r93, int i) {
        super(1);
        this.$t = i;
        this.l2 = redPacketInfo;
        this.l3 = redPacketSendTask;
        this.l1 = publishModel;
        this.j4 = j;
        this.l0 = c0r93;
    }
}

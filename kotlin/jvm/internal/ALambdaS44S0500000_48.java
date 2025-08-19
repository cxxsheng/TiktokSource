package kotlin.jvm.internal;

import X.C1024870cfS;
import X.C1D3Y;
import X.C1D4F;
import X.C1D4J;
import X.C1D4R;
import X.C1D4S;
import X.C1D4T;
import X.C2254011D4a;
import X.C2254041D4d;
import X.C2254051D4e;
import X.C533360Kp9;
import X.InterfaceC2254111D4k;
import X.InterfaceC2254121D4l;
import X.InterfaceC576170Mc0;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager;
import com.ss.android.ugc.aweme.familiar.notice.FTDShowResult;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.FacialGuessCell;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ALambdaS44S0500000_48 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S0500000_48 aLambdaS44S0500000_48, Object obj) {
        C1D4T c1d4t;
        boolean z;
        C2254011D4a c2254011D4a;
        Object next;
        FTDShowResult bubbleShowResult = (FTDShowResult) obj;
        Intrinsics.checkNotNullParameter(bubbleShowResult, "bubbleShowResult");
        ((FTDHandlerManager) aLambdaS44S0500000_48.l4).LJIILIIL((C1024870cfS) aLambdaS44S0500000_48.l0, bubbleShowResult);
        List list = (List) aLambdaS44S0500000_48.l3;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C1D4T) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof C1D4T)) {
                next = null;
            }
            c1d4t = (C1D4T) next;
        } else {
            c1d4t = null;
        }
        if (c1d4t != null && (c2254011D4a = c1d4t.LIZJ) != null && c2254011D4a.LIZIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            final FTDHandlerManager fTDHandlerManager = (FTDHandlerManager) aLambdaS44S0500000_48.l4;
            C1024870cfS c1024870cfS = (C1024870cfS) aLambdaS44S0500000_48.l0;
            final InterfaceC2254111D4k interfaceC2254111D4k = (InterfaceC2254111D4k) aLambdaS44S0500000_48.l1;
            fTDHandlerManager.getClass();
            if (!c1024870cfS.LIZIZ.contains(FTDShowResult.BASE_DOT_SUCCESS) && !c1024870cfS.LIZIZ.contains(FTDShowResult.BASE_DOT_FAIL)) {
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager$showBaseDotObservable$1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<FTDShowResult> emitter) {
                        C1D4F c1d4fLJFF;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        FTDHandlerManager fTDHandlerManager2 = fTDHandlerManager;
                        InterfaceC2254111D4k interfaceC2254111D4k2 = interfaceC2254111D4k;
                        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(emitter, (ObservableEmitter<FTDShowResult>) 93);
                        fTDHandlerManager2.getClass();
                        if (interfaceC2254111D4k2 instanceof C2254041D4d) {
                            c1d4fLJFF = (C1D4F) fTDHandlerManager2.LJII.getValue();
                            Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                        } else if (interfaceC2254111D4k2 instanceof C1D4R) {
                            c1d4fLJFF = (C1D4F) fTDHandlerManager2.LJIIIIZZ.getValue();
                            Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                        } else if (interfaceC2254111D4k2 instanceof C2254051D4e) {
                            c1d4fLJFF = (C1D4F) fTDHandlerManager2.LJIIIZ.getValue();
                            Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                        } else if (interfaceC2254111D4k2 instanceof C1D4S) {
                            c1d4fLJFF = fTDHandlerManager2.LJ();
                            Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                        } else if (interfaceC2254111D4k2 instanceof C1D4J) {
                            c1d4fLJFF = fTDHandlerManager2.LJFF();
                            Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                        } else {
                            if (interfaceC2254111D4k2 instanceof C1D4T) {
                                c1d4fLJFF = (C1D4F) fTDHandlerManager2.LJIIL.getValue();
                                Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                            }
                            aLambdaS932S0100000_48.invoke(FTDShowResult.BASE_DOT_FAIL);
                        }
                        if (c1d4fLJFF != null) {
                            c1d4fLJFF.LIZJ(interfaceC2254111D4k2, aLambdaS932S0100000_48);
                            return;
                        }
                        aLambdaS932S0100000_48.invoke(FTDShowResult.BASE_DOT_FAIL);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                return observableCreate;
            }
            Observable observableEmpty = Observable.empty();
            Intrinsics.checkNotNull(observableEmpty);
            return observableEmpty;
        }
        final FTDHandlerManager fTDHandlerManager2 = (FTDHandlerManager) aLambdaS44S0500000_48.l4;
        FamiliarDotType familiarDotType = (FamiliarDotType) aLambdaS44S0500000_48.l2;
        final InterfaceC2254111D4k interfaceC2254111D4k2 = (InterfaceC2254111D4k) aLambdaS44S0500000_48.l1;
        fTDHandlerManager2.getClass();
        if (bubbleShowResult == FTDShowResult.BUBBLE_SHOWING) {
            ((C1D4F) fTDHandlerManager2.LJII.getValue()).LIZIZ(null);
            ((C1D4F) fTDHandlerManager2.LJIIIIZZ.getValue()).LIZIZ(null);
            ((C1D4F) fTDHandlerManager2.LJIIIZ.getValue()).LIZIZ(null);
            fTDHandlerManager2.LJ().LIZIZ(null);
            fTDHandlerManager2.LJFF().LIZIZ(null);
            C1D3Y.LIZ = familiarDotType;
            Observable observableEmpty2 = Observable.empty();
            Intrinsics.checkNotNull(observableEmpty2);
            return observableEmpty2;
        }
        C1D3Y.LIZ = null;
        Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.familiar.dot.processor.FTDHandlerManager$showBaseDotObservable$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<FTDShowResult> emitter) {
                C1D4F c1d4fLJFF;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                FTDHandlerManager fTDHandlerManager22 = fTDHandlerManager2;
                InterfaceC2254111D4k interfaceC2254111D4k22 = interfaceC2254111D4k2;
                ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(emitter, (ObservableEmitter<FTDShowResult>) 93);
                fTDHandlerManager22.getClass();
                if (interfaceC2254111D4k22 instanceof C2254041D4d) {
                    c1d4fLJFF = (C1D4F) fTDHandlerManager22.LJII.getValue();
                    Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                } else if (interfaceC2254111D4k22 instanceof C1D4R) {
                    c1d4fLJFF = (C1D4F) fTDHandlerManager22.LJIIIIZZ.getValue();
                    Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                } else if (interfaceC2254111D4k22 instanceof C2254051D4e) {
                    c1d4fLJFF = (C1D4F) fTDHandlerManager22.LJIIIZ.getValue();
                    Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                } else if (interfaceC2254111D4k22 instanceof C1D4S) {
                    c1d4fLJFF = fTDHandlerManager22.LJ();
                    Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                } else if (interfaceC2254111D4k22 instanceof C1D4J) {
                    c1d4fLJFF = fTDHandlerManager22.LJFF();
                    Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                } else {
                    if (interfaceC2254111D4k22 instanceof C1D4T) {
                        c1d4fLJFF = (C1D4F) fTDHandlerManager22.LJIIL.getValue();
                        Intrinsics.checkNotNull(c1d4fLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.dot.handler.AbsFTDHandler<com.ss.android.ugc.aweme.familiar.notice.IFTDData>");
                    }
                    aLambdaS932S0100000_48.invoke(FTDShowResult.BASE_DOT_FAIL);
                }
                if (c1d4fLJFF != null) {
                    c1d4fLJFF.LIZJ(interfaceC2254111D4k22, aLambdaS932S0100000_48);
                    return;
                }
                aLambdaS932S0100000_48.invoke(FTDShowResult.BASE_DOT_FAIL);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        return observableCreate2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S0500000_48 aLambdaS44S0500000_48, Object obj) {
        String conversationId;
        Long lValueOf;
        SessionInfo sessionInfo;
        RecognizeSenseAnswerGetResponse recognizeSenseAnswerGetResponse = (RecognizeSenseAnswerGetResponse) obj;
        if (recognizeSenseAnswerGetResponse != null) {
            FacialGuessCell facialGuessCell = (FacialGuessCell) aLambdaS44S0500000_48.l4;
            facialGuessCell.p = recognizeSenseAnswerGetResponse;
            facialGuessCell.i = recognizeSenseAnswerGetResponse.LJJLIIIJLJLI();
            ((FacialGuessCell) aLambdaS44S0500000_48.l4).j = recognizeSenseAnswerGetResponse.LJJLIIIJLLLLLLLZ();
            ((FacialGuessCell) aLambdaS44S0500000_48.l4).LJIJJ(recognizeSenseAnswerGetResponse);
        } else {
            String secExerciseUid = ((FacialGuessContent) aLambdaS44S0500000_48.l0).getSecExerciseUid();
            String str = "";
            if (secExerciseUid == null) {
                secExerciseUid = "";
            }
            String secExerciseId = ((FacialGuessContent) aLambdaS44S0500000_48.l0).getSecExerciseId();
            if (secExerciseId == null) {
                secExerciseId = "";
            }
            String secAnswerUid = ((FacialGuessContent) aLambdaS44S0500000_48.l0).getSecAnswerUid();
            if (secAnswerUid == null) {
                secAnswerUid = "";
            }
            String secExerciseAnswerId = ((FacialGuessContent) aLambdaS44S0500000_48.l0).getSecExerciseAnswerId();
            if (secExerciseAnswerId != null) {
                str = secExerciseAnswerId;
            }
            InterfaceC576170Mc0 interfaceC576170Mc0 = ((FacialGuessCell) aLambdaS44S0500000_48.l4).e;
            Integer numValueOf = null;
            if (interfaceC576170Mc0 != null && (sessionInfo = interfaceC576170Mc0.getSessionInfo()) != null) {
                conversationId = sessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            Conversation conversation = (Conversation) aLambdaS44S0500000_48.l1;
            if (conversation != null) {
                lValueOf = Long.valueOf(conversation.getConversationShortId());
            } else {
                lValueOf = null;
            }
            Conversation conversation2 = (Conversation) aLambdaS44S0500000_48.l1;
            if (conversation2 != null) {
                numValueOf = Integer.valueOf(conversation2.getConversationType());
            }
            ((IMFacialRequestViewModel) aLambdaS44S0500000_48.l3).cl1(new C533360Kp9(secExerciseId, secExerciseUid, secAnswerUid, str, 1, conversationId, lValueOf, numValueOf, Long.valueOf(((RefMsgHint) aLambdaS44S0500000_48.l2).getRefMsgId()), Boolean.TRUE), new ALambdaS932S0100000_48((FacialGuessCell) aLambdaS44S0500000_48.l4, 169), AFLambdaS377S0000000_19.get$arr$(368));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS44S0500000_48(FTDHandlerManager fTDHandlerManager, FTDHandlerManager fTDHandlerManager2, C1024870cfS c1024870cfS, List<? extends InterfaceC2254121D4l> list, InterfaceC2254111D4k interfaceC2254111D4k, FamiliarDotType familiarDotType) {
        super(1);
        this.$t = familiarDotType;
        this.l4 = fTDHandlerManager;
        this.l0 = fTDHandlerManager2;
        this.l3 = c1024870cfS;
        this.l1 = list;
        this.l2 = interfaceC2254111D4k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS44S0500000_48(FacialGuessCell facialGuessCell, FacialGuessContent facialGuessContent, Conversation conversation, RefMsgHint refMsgHint, IMFacialRequestViewModel iMFacialRequestViewModel, int i) {
        super(1);
        this.$t = i;
        this.l4 = facialGuessCell;
        this.l0 = facialGuessContent;
        this.l1 = conversation;
        this.l2 = refMsgHint;
        this.l3 = iMFacialRequestViewModel;
    }
}

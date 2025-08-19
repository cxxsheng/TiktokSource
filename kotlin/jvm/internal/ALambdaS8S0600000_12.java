package kotlin.jvm.internal;

import X.C0L8U;
import X.C0L99;
import X.C0L9C;
import X.C0LA5;
import X.C0LA6;
import X.C0LE5;
import X.C0LE7;
import X.C0LEA;
import X.C1G59;
import X.C410370FwG;
import X.C530450KkS;
import X.C567970M9g;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.FlashSticker;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import com.ss.android.ugc.aweme.social.modelparser.EditComposerModelParser;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS8S0600000_12 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S0600000_12 aLambdaS8S0600000_12) {
        SessionListLogic sessionListLogic = (SessionListLogic) aLambdaS8S0600000_12.l5;
        sessionListLogic.setState(new ALambdaS22S0600000_12((TraceLog) aLambdaS8S0600000_12.l4, (TraceLog) aLambdaS8S0600000_12.l0, (List<? extends SessionInteract>) sessionListLogic, (SessionListLogic) aLambdaS8S0600000_12.l1, (List<? extends SessionInteract>) aLambdaS8S0600000_12.l2, (SessionListState.LoadMoreStatus) aLambdaS8S0600000_12.l3, (Ref.BooleanRef) 4));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S0600000_12 aLambdaS8S0600000_12) throws NumberFormatException {
        VideoComposerServiceImpl videoComposerServiceImpl = (VideoComposerServiceImpl) aLambdaS8S0600000_12.l5;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS8S0600000_12.l1;
        Intent intent = (Intent) ((Ref.ObjectRef) aLambdaS8S0600000_12.l2).element;
        VideoComposer videoComposer = (VideoComposer) aLambdaS8S0600000_12.l4;
        Activity activity = (Activity) aLambdaS8S0600000_12.l0;
        Function2 function2 = (Function2) aLambdaS8S0600000_12.l3;
        videoComposerServiceImpl.getClass();
        VideoComposerServiceImpl.LIZLLL(videoPublishEditModel, intent, videoComposer, activity, function2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S0600000_12 aLambdaS8S0600000_12) throws JSONException, NumberFormatException {
        FlashSticker flashSticker;
        List<C0LE5> list;
        C0LA6 c0la6;
        List<C0LE5> list2;
        float fFloatValue;
        C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> parseStickers: go preview block");
        EditComposerModelParser editComposerModelParser = (EditComposerModelParser) aLambdaS8S0600000_12.l5;
        ArrayList<StickerItemModel> arrayListLIZ = new C0LE7(editComposerModelParser.LIZIZ.LJIIJ).LIZ(editComposerModelParser.LJFF);
        ChallengeCenter challengeCenter = (ChallengeCenter) ((Intent) aLambdaS8S0600000_12.l2).getParcelableExtra("challenge_center");
        Object obj = null;
        if (challengeCenter == null) {
            challengeCenter = new ChallengeCenter(new ArrayList(), new HashMap());
            ((Intent) aLambdaS8S0600000_12.l2).putExtra("challenge_center", (Parcelable) challengeCenter);
        }
        List<C0L9C> list3 = (List) aLambdaS8S0600000_12.l1;
        if (list3 != null) {
            for (C0L9C c0l9c : list3) {
                IChallengeCenter.Type type = IChallengeCenter.Type.STICKER;
                IChallengeCenter.Status status = IChallengeCenter.Status.EDIT;
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = c0l9c.LIZ.getName();
                aVChallenge.setWithStickerOnEditPage(1);
                aVChallenge.initOffsetX = c0l9c.LIZ.getBasic().getLocation().getX();
                aVChallenge.initOffsetY = c0l9c.LIZ.getBasic().getLocation().getY();
                challengeCenter.offerChallenge(type, status, aVChallenge);
            }
        }
        List<C0L99> list4 = (List) aLambdaS8S0600000_12.l3;
        Intent intent = (Intent) aLambdaS8S0600000_12.l2;
        Intrinsics.checkNotNullParameter(intent, "intent");
        ArrayList arrayList = new ArrayList();
        if (list4 != null) {
            for (C0L99 c0l99 : list4) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("nickName", c0l99.LIZ.getUser().getNickname());
                jSONObject.put("uid", c0l99.LIZ.getUser().getUserId());
                jSONObject.put("secUid", c0l99.LIZ.getUser().getSecUserId());
                jSONObject.put("followStatus", c0l99.LIZ.getUser().getFollowStatus());
                jSONObject.put("centerX", Float.valueOf(c0l99.LIZ.getBasic().getLocation().getX()));
                jSONObject.put("centerY", Float.valueOf(c0l99.LIZ.getBasic().getLocation().getY()));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        if (!arrayList.isEmpty()) {
            intent.putStringArrayListExtra("extra_sticker_mention", C567970M9g.LIZ(arrayList));
        }
        C0LA6 c0la62 = ((EditComposerModelParser) aLambdaS8S0600000_12.l5).LIZIZ.LJIIJ;
        if (c0la62 != null) {
            flashSticker = c0la62.LJII;
        } else {
            flashSticker = null;
        }
        Intent intent2 = (Intent) aLambdaS8S0600000_12.l2;
        Intrinsics.checkNotNullParameter(intent2, "intent");
        if (flashSticker != null && C0L8U.LIZ()) {
            if (flashSticker.getInteractStickerStruct() != null) {
                intent2.putExtra("flash_mob_model", (Serializable) flashSticker.getInteractStickerStruct());
            }
            if (flashSticker.getFlashMobExtraData() != null) {
                FlashMobExtraData flashMobExtraData = flashSticker.getFlashMobExtraData();
                if (!(flashMobExtraData instanceof Serializable)) {
                    flashMobExtraData = null;
                }
                intent2.putExtra("flash_mob_extra_data", (Serializable) flashMobExtraData);
            }
        }
        InfoStickerModel infoStickerModel = (InfoStickerModel) aLambdaS8S0600000_12.l4;
        Iterator<StickerItemModel> it = arrayListLIZ.iterator();
        while (it.hasNext()) {
            infoStickerModel.addSticker(it.next());
        }
        ((Intent) aLambdaS8S0600000_12.l2).putExtra("infosticker_model", (Parcelable) aLambdaS8S0600000_12.l4);
        C0LA6 c0la63 = ((EditComposerModelParser) aLambdaS8S0600000_12.l5).LIZIZ.LJIIJ;
        if (c0la63 != null) {
            list = c0la63.LIZLLL;
        } else {
            list = null;
        }
        if (!C410370FwG.LIZ(list) && (c0la6 = ((EditComposerModelParser) aLambdaS8S0600000_12.l5).LIZIZ.LJIIJ) != null && (list2 = c0la6.LIZLLL) != null) {
            Iterator<T> it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (C0LA5.LIZIZ((C0LE5) next)) {
                    obj = next;
                    break;
                }
            }
            C0LE5 c0le5 = (C0LE5) obj;
            if (c0le5 != null) {
                StickerItemModel stickerItemModelLJIIIIZZ = C0LEA.LJIIIIZZ(c0le5, ((EditComposerModelParser) aLambdaS8S0600000_12.l5).LJFF);
                Pair<Float, Float> pair = c0le5.LJFF;
                float fFloatValue2 = 0.0f;
                if (pair != null) {
                    fFloatValue = pair.getFirst().floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                stickerItemModelLJIIIIZZ.currentOffsetX = fFloatValue;
                Pair<Float, Float> pair2 = c0le5.LJFF;
                if (pair2 != null) {
                    fFloatValue2 = pair2.getSecond().floatValue();
                }
                stickerItemModelLJIIIIZZ.currentOffsetY = fFloatValue2;
                ((Intent) aLambdaS8S0600000_12.l2).putExtra("extra_forward_text_sticker", (Parcelable) stickerItemModelLJIIIIZZ);
            }
        }
        C1G59.LIZJ(C530450KkS.LIZIZ, "VideoComposerAdapter -> parseStickers: resume");
        Continuation continuation = (Continuation) aLambdaS8S0600000_12.l0;
        Unit unit = Unit.INSTANCE;
        Result.m1866constructorimpl(unit);
        continuation.resumeWith(unit);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S0600000_12(SessionListLogic sessionListLogic, SessionListLogic sessionListLogic2, TraceLog traceLog, List<? extends SessionInteract> list, List<? extends SessionInteract> list2, SessionListState.LoadMoreStatus loadMoreStatus, Ref.BooleanRef booleanRef) {
        super(0);
        this.$t = booleanRef;
        this.l5 = sessionListLogic;
        this.l4 = sessionListLogic2;
        this.l0 = traceLog;
        this.l1 = list;
        this.l2 = list2;
        this.l3 = loadMoreStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S0600000_12(EditComposerModelParser editComposerModelParser, EditComposerModelParser editComposerModelParser2, Intent intent, List<C0L9C> list, List<C0L99> list2, InfoStickerModel infoStickerModel, Continuation<? super Unit> continuation) {
        super(0);
        this.$t = continuation;
        this.l5 = editComposerModelParser;
        this.l2 = editComposerModelParser2;
        this.l1 = intent;
        this.l3 = list;
        this.l4 = list2;
        this.l0 = infoStickerModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS8S0600000_12(VideoComposerServiceImpl videoComposerServiceImpl, VideoComposerServiceImpl videoComposerServiceImpl2, VideoPublishEditModel videoPublishEditModel, Ref.ObjectRef<Intent> objectRef, VideoComposer videoComposer, Activity activity, Function2<? super String, ? super String, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l5 = videoComposerServiceImpl;
        this.l1 = videoComposerServiceImpl2;
        this.l2 = videoPublishEditModel;
        this.l4 = objectRef;
        this.l0 = videoComposer;
        this.l3 = activity;
    }
}

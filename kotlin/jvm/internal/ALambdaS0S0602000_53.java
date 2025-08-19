package kotlin.jvm.internal;

import X.C0L99;
import X.C0L9C;
import X.C736340Snl;
import X.C737040Sot;
import X.C738640SrT;
import X.C739010Ss4;
import X.C744140T0v;
import android.content.Context;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.services.composer.edit.HashTagStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.MentionStickerConfigCompat;
import com.ss.android.ugc.aweme.services.social.composer.slabs.HashtagStickerPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InteractStickerPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.StickerPublishModel;
import com.ss.android.ugc.aweme.social.edit.EditComposerSilentStickerParser;
import com.ss.android.ugc.aweme.social.modelparser.ModelSilentStickerParser;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.HashTagStickerComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.MentionStickerComponent;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.ugc.aweme.creation.base.User;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* loaded from: classes50.dex */
public class ALambdaS0S0602000_53 extends Lambda implements Function0 {
    public final int $t;
    public int i6;
    public int i7;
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
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0602000_53 aLambdaS0S0602000_53) {
        HashTagStickerComponent hashTagStickerComponent = (HashTagStickerComponent) aLambdaS0S0602000_53.l1;
        Context context = (Context) aLambdaS0S0602000_53.l0;
        HashtagStruct hashtagStruct = new HashtagStruct();
        hashtagStruct.setHashtagName(((HashTagStickerConfigCompat) aLambdaS0S0602000_53.l2).getName());
        HashTagSticker hashTagStickerWi0 = hashTagStickerComponent.wi0(context, hashtagStruct, null, null, new ALambdaS937S0100000_53((HashTagStickerConfigCompat) aLambdaS0S0602000_53.l2, 112));
        C736340Snl c736340Snl = ((EditComposerSilentStickerParser) aLambdaS0S0602000_53.l5).LIZJ;
        if (c736340Snl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContainerService");
            c736340Snl = null;
        }
        c736340Snl.LJJL(TuplesKt.to(Integer.valueOf(aLambdaS0S0602000_53.i7), Integer.valueOf(aLambdaS0S0602000_53.i6)));
        String str = ((C744140T0v) aLambdaS0S0602000_53.l4).LIZ;
        if (str != null) {
            int iLJJJIL = hashTagStickerWi0.LJJJIL();
            C744140T0v c744140T0v = (C744140T0v) aLambdaS0S0602000_53.l4;
            String strLLIILZL = hashTagStickerWi0.LLIILZL(iLJJJIL, c744140T0v.LIZIZ, c744140T0v.LIZJ, str);
            if (strLLIILZL != null) {
                StickerItemModel stickerItemModelLJ = C739010Ss4.LJ(hashTagStickerWi0, hashTagStickerWi0.LJJJIL(), strLLIILZL);
                Continuation continuation = (Continuation) aLambdaS0S0602000_53.l3;
                HashtagStickerPublishModel hashtagStickerPublishModel = new HashtagStickerPublishModel(((HashTagStickerConfigCompat) aLambdaS0S0602000_53.l2).getName(), stickerItemModelLJ, C739010Ss4.LIZJ(hashTagStickerWi0, AFLambdaS466S0000000_52.get$arr$(2), AFLambdaS466S0000000_52.get$arr$(3), null));
                Result.m1866constructorimpl(hashtagStickerPublishModel);
                continuation.resumeWith(hashtagStickerPublishModel);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0602000_53 aLambdaS0S0602000_53) {
        MentionStickerComponent mentionStickerComponent = (MentionStickerComponent) aLambdaS0S0602000_53.l2;
        Context context = (Context) aLambdaS0S0602000_53.l0;
        MentionStruct mentionStruct = new MentionStruct();
        MentionStickerConfigCompat mentionStickerConfigCompat = (MentionStickerConfigCompat) aLambdaS0S0602000_53.l3;
        mentionStruct.setUserId(mentionStickerConfigCompat.getUser().getUserId());
        mentionStruct.setSecUid(mentionStickerConfigCompat.getUser().getSecUserId());
        mentionStruct.setUsername(mentionStickerConfigCompat.getUser().getNickname());
        mentionStruct.setFollowStatus(mentionStickerConfigCompat.getUser().getFollowStatus());
        C737040Sot c737040SotML = mentionStickerComponent.mL(context, mentionStruct, null, null, new ALambdaS937S0100000_53((MentionStickerConfigCompat) aLambdaS0S0602000_53.l3, 114));
        C736340Snl c736340Snl = ((EditComposerSilentStickerParser) aLambdaS0S0602000_53.l5).LIZJ;
        if (c736340Snl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContainerService");
            c736340Snl = null;
        }
        c736340Snl.LJJL(TuplesKt.to(Integer.valueOf(aLambdaS0S0602000_53.i7), Integer.valueOf(aLambdaS0S0602000_53.i6)));
        String str = ((C744140T0v) aLambdaS0S0602000_53.l4).LIZ;
        if (str != null) {
            int iLJJJIL = c737040SotML.LJJJIL();
            C744140T0v c744140T0v = (C744140T0v) aLambdaS0S0602000_53.l4;
            String strLLIILZL = c737040SotML.LLIILZL(iLJJJIL, c744140T0v.LIZIZ, c744140T0v.LIZJ, str);
            if (strLLIILZL != null) {
                StickerItemModel stickerItemModelLIZLLL = C738640SrT.LIZLLL(c737040SotML, c737040SotML.LJJJIL(), strLLIILZL);
                Continuation continuation = (Continuation) aLambdaS0S0602000_53.l1;
                InteractStickerPublishModel interactStickerPublishModel = new InteractStickerPublishModel(stickerItemModelLIZLLL, C738640SrT.LIZ(c737040SotML, AFLambdaS466S0000000_52.get$arr$(4), AFLambdaS466S0000000_52.get$arr$(5), null));
                Result.m1866constructorimpl(interactStickerPublishModel);
                continuation.resumeWith(interactStickerPublishModel);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S0602000_53 aLambdaS0S0602000_53) {
        HashTagStickerComponent hashTagStickerComponent = (HashTagStickerComponent) aLambdaS0S0602000_53.l1;
        Context context = (Context) aLambdaS0S0602000_53.l0;
        HashtagStruct hashtagStruct = new HashtagStruct();
        hashtagStruct.setHashtagName(((C0L9C) aLambdaS0S0602000_53.l2).LIZ.getName());
        HashTagSticker hashTagStickerWi0 = hashTagStickerComponent.wi0(context, hashtagStruct, null, null, new ALambdaS937S0100000_53((C0L9C) aLambdaS0S0602000_53.l2, 117));
        C736340Snl c736340Snl = ((ModelSilentStickerParser) aLambdaS0S0602000_53.l5).LIZJ;
        if (c736340Snl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContainerService");
            c736340Snl = null;
        }
        c736340Snl.LJJL(TuplesKt.to(Integer.valueOf(aLambdaS0S0602000_53.i7), Integer.valueOf(aLambdaS0S0602000_53.i6)));
        String str = ((C744140T0v) aLambdaS0S0602000_53.l4).LIZ;
        if (str != null) {
            int iLJJJIL = hashTagStickerWi0.LJJJIL();
            C744140T0v c744140T0v = (C744140T0v) aLambdaS0S0602000_53.l4;
            String strLLIILZL = hashTagStickerWi0.LLIILZL(iLJJJIL, c744140T0v.LIZIZ, c744140T0v.LIZJ, str);
            if (strLLIILZL != null) {
                StickerItemModel stickerItemModelLJ = C739010Ss4.LJ(hashTagStickerWi0, hashTagStickerWi0.LJJJIL(), strLLIILZL);
                Continuation continuation = (Continuation) aLambdaS0S0602000_53.l3;
                HashtagStickerPublishModel hashtagStickerPublishModel = new HashtagStickerPublishModel(((C0L9C) aLambdaS0S0602000_53.l2).LIZ.getName(), stickerItemModelLJ, C739010Ss4.LIZJ(hashTagStickerWi0, AFLambdaS466S0000000_52.get$arr$(2), AFLambdaS466S0000000_52.get$arr$(3), null));
                Result.m1866constructorimpl(hashtagStickerPublishModel);
                continuation.resumeWith(hashtagStickerPublishModel);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S0602000_53 aLambdaS0S0602000_53) {
        String userId;
        String secUserId;
        int followStatus;
        String nickname;
        MentionStickerComponent mentionStickerComponent = (MentionStickerComponent) aLambdaS0S0602000_53.l2;
        Context context = (Context) aLambdaS0S0602000_53.l0;
        MentionStruct mentionStruct = new MentionStruct();
        C0L99 c0l99 = (C0L99) aLambdaS0S0602000_53.l3;
        User user = c0l99.LIZ.getUser();
        String str = "";
        if (user == null || (userId = user.getUserId()) == null) {
            userId = "";
        }
        mentionStruct.setUserId(userId);
        User user2 = c0l99.LIZ.getUser();
        if (user2 == null || (secUserId = user2.getSecUserId()) == null) {
            secUserId = "";
        }
        mentionStruct.setSecUid(secUserId);
        User user3 = c0l99.LIZ.getUser();
        if (user3 != null && (nickname = user3.getNickname()) != null) {
            str = nickname;
        }
        mentionStruct.setUsername(str);
        User user4 = c0l99.LIZ.getUser();
        if (user4 != null) {
            followStatus = user4.getFollowStatus();
        } else {
            followStatus = 0;
        }
        mentionStruct.setFollowStatus(followStatus);
        C737040Sot c737040SotML = mentionStickerComponent.mL(context, mentionStruct, null, null, new ALambdaS937S0100000_53((C0L99) aLambdaS0S0602000_53.l3, 119));
        C736340Snl c736340Snl = ((ModelSilentStickerParser) aLambdaS0S0602000_53.l5).LIZJ;
        if (c736340Snl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerContainerService");
            c736340Snl = null;
        }
        c736340Snl.LJJL(TuplesKt.to(Integer.valueOf(aLambdaS0S0602000_53.i7), Integer.valueOf(aLambdaS0S0602000_53.i6)));
        String str2 = ((C744140T0v) aLambdaS0S0602000_53.l4).LIZ;
        if (str2 != null) {
            int iLJJJIL = c737040SotML.LJJJIL();
            C744140T0v c744140T0v = (C744140T0v) aLambdaS0S0602000_53.l4;
            String strLLIILZL = c737040SotML.LLIILZL(iLJJJIL, c744140T0v.LIZIZ, c744140T0v.LIZJ, str2);
            if (strLLIILZL != null) {
                StickerItemModel stickerItemModelLIZLLL = C738640SrT.LIZLLL(c737040SotML, c737040SotML.LJJJIL(), strLLIILZL);
                Continuation continuation = (Continuation) aLambdaS0S0602000_53.l1;
                InteractStickerPublishModel interactStickerPublishModel = new InteractStickerPublishModel(stickerItemModelLIZLLL, C738640SrT.LIZ(c737040SotML, AFLambdaS466S0000000_52.get$arr$(4), AFLambdaS466S0000000_52.get$arr$(5), null));
                Result.m1866constructorimpl(interactStickerPublishModel);
                continuation.resumeWith(interactStickerPublishModel);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0602000_53(MentionStickerComponent mentionStickerComponent, MentionStickerComponent mentionStickerComponent2, Context context, EditComposerSilentStickerParser editComposerSilentStickerParser, int i, int i2, C744140T0v c744140T0v, Continuation<? super StickerPublishModel> continuation, MentionStickerConfigCompat mentionStickerConfigCompat) {
        super(0);
        this.$t = mentionStickerConfigCompat;
        this.l2 = mentionStickerComponent;
        this.l0 = mentionStickerComponent2;
        this.l5 = context;
        this.i7 = editComposerSilentStickerParser;
        this.i6 = i;
        this.l4 = i2;
        this.l1 = c744140T0v;
        this.l3 = continuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0602000_53(MentionStickerComponent mentionStickerComponent, MentionStickerComponent mentionStickerComponent2, Context context, ModelSilentStickerParser modelSilentStickerParser, int i, int i2, C744140T0v c744140T0v, Continuation<? super StickerPublishModel> continuation, C0L99 c0l99) {
        super(0);
        this.$t = c0l99;
        this.l2 = mentionStickerComponent;
        this.l0 = mentionStickerComponent2;
        this.l5 = context;
        this.i7 = modelSilentStickerParser;
        this.i6 = i;
        this.l4 = i2;
        this.l1 = c744140T0v;
        this.l3 = continuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0602000_53(HashTagStickerComponent hashTagStickerComponent, HashTagStickerComponent hashTagStickerComponent2, Context context, EditComposerSilentStickerParser editComposerSilentStickerParser, int i, int i2, C744140T0v c744140T0v, Continuation<? super StickerPublishModel> continuation, HashTagStickerConfigCompat hashTagStickerConfigCompat) {
        super(0);
        this.$t = hashTagStickerConfigCompat;
        this.l1 = hashTagStickerComponent;
        this.l0 = hashTagStickerComponent2;
        this.l5 = context;
        this.i7 = editComposerSilentStickerParser;
        this.i6 = i;
        this.l4 = i2;
        this.l3 = c744140T0v;
        this.l2 = continuation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S0602000_53(HashTagStickerComponent hashTagStickerComponent, HashTagStickerComponent hashTagStickerComponent2, Context context, ModelSilentStickerParser modelSilentStickerParser, int i, int i2, C744140T0v c744140T0v, Continuation<? super StickerPublishModel> continuation, C0L9C c0l9c) {
        super(0);
        this.$t = c0l9c;
        this.l1 = hashTagStickerComponent;
        this.l0 = hashTagStickerComponent2;
        this.l5 = context;
        this.i7 = modelSilentStickerParser;
        this.i6 = i;
        this.l4 = i2;
        this.l3 = c744140T0v;
        this.l2 = continuation;
    }
}

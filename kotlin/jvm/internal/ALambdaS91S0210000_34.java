package kotlin.jvm.internal;

import X.C1716010ueC;
import X.C1741480vJH;
import com.aweme.im.platform.host.business.crossplatform.jsruntime.ChatRoomJsRuntimeLogic;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.load.SimplePaging;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public class ALambdaS91S0210000_34 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS91S0210000_34 aLambdaS91S0210000_34) {
        return ((ChatRoomJsRuntimeLogic) aLambdaS91S0210000_34.l1).LJIILLIIL((JSONObject) aLambdaS91S0210000_34.l0, aLambdaS91S0210000_34.z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS91S0210000_34 aLambdaS91S0210000_34) {
        String string;
        HashMap map = new HashMap();
        EmojiDetailParams emojiDetailParams = (EmojiDetailParams) aLambdaS91S0210000_34.l1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS91S0210000_34.l0;
        String str = emojiDetailParams.LJIIJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("chat_type", str);
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        map.put("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emojiDetailParams.LIZJ)));
        map.put("enter_from", objectRef.element);
        if (ABIMEmojiMobOpt.LIZ()) {
            map.put("enter_method", "click_similar_add_btn");
        } else {
            String str3 = emojiDetailParams.LJIIJJI;
            if (str3 == null) {
                str3 = "";
            }
            map.put("enter_method", str3);
        }
        Emoji emoji = emojiDetailParams.LIZIZ;
        if (emoji == null || (string = emoji.getSingleHeyCanId()) == null) {
            Emoji emoji2 = emojiDetailParams.LIZIZ;
            if (emoji2 == null) {
                string = "";
            } else {
                string = Long.valueOf(emoji2.getId()).toString();
            }
        }
        map.put("emoji_id", string);
        String strValueOf = String.valueOf(emojiDetailParams.LIZIZ.getResourcesId());
        if (strValueOf == null) {
            strValueOf = "";
        }
        map.put("emoji_set_id", strValueOf);
        String stickerInfoSource = emojiDetailParams.LIZIZ.getStickerInfoSource();
        if (stickerInfoSource == null) {
            stickerInfoSource = "";
        }
        map.put("emoji_source", stickerInfoSource);
        String strValueOf2 = String.valueOf(emojiDetailParams.LJIILLIIL);
        if (strValueOf2 == null) {
            strValueOf2 = "";
        }
        map.put("conversation_id", strValueOf2);
        String str4 = emojiDetailParams.LJJIIZI;
        if (str4 != null) {
            str2 = str4;
        }
        map.put("to_user_id", str2);
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH.LIZ.LJI(((EmojiDetailParams) aLambdaS91S0210000_34.l1).LIZIZ, map, aLambdaS91S0210000_34.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS91S0210000_34 aLambdaS91S0210000_34) {
        int i;
        SimplePaging simplePaging = (SimplePaging) aLambdaS91S0210000_34.l1;
        if (aLambdaS91S0210000_34.z2) {
            i = 2;
        } else {
            i = 0;
        }
        simplePaging.LJIIJ = i;
        String str = simplePaging.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdk return append size is ");
        sb.append(((List) aLambdaS91S0210000_34.l0).size());
        sb.append(", complete = ");
        sb.append(aLambdaS91S0210000_34.z2);
        IMLog.i(str, StringBuilderCache.release(sb));
        if (!((List) aLambdaS91S0210000_34.l0).isEmpty()) {
            SimplePaging simplePaging2 = (SimplePaging) aLambdaS91S0210000_34.l1;
            simplePaging2.LJIIIIZZ -= ((ArrayList) simplePaging2.LJIIL).size();
            SimplePaging simplePaging3 = (SimplePaging) aLambdaS91S0210000_34.l1;
            if (simplePaging3.LJIIIIZZ > 0 && !simplePaging3.LJIIJJI) {
                simplePaging3.LIZ();
            }
            int size = ((ArrayList) ((SimplePaging) aLambdaS91S0210000_34.l1).LJIIL).size() - 1;
            ((ArrayList) ((SimplePaging) aLambdaS91S0210000_34.l1).LJIIL).addAll((List) aLambdaS91S0210000_34.l0);
            SimplePaging simplePaging4 = (SimplePaging) aLambdaS91S0210000_34.l1;
            Object obj = simplePaging4.LIZLLL;
            if (obj != null) {
                ((C1716010ueC) obj).LIZ(size, ((List) aLambdaS91S0210000_34.l0).size(), simplePaging4.LJIIL);
            }
        } else {
            Object obj2 = ((SimplePaging) aLambdaS91S0210000_34.l1).LIZLLL;
            if (obj2 != null) {
                ((C1716010ueC) obj2).LIZ(0, 0, new ArrayList());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS91S0210000_34 aLambdaS91S0210000_34) {
        int i;
        SimplePaging simplePaging = (SimplePaging) aLambdaS91S0210000_34.l1;
        if (aLambdaS91S0210000_34.z2) {
            i = 2;
        } else {
            i = 0;
        }
        simplePaging.LJIIIZ = i;
        simplePaging.LJIILLIIL = false;
        simplePaging.LJIJ = true;
        String str = simplePaging.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdk return prepend size is ");
        sb.append(((List) aLambdaS91S0210000_34.l0).size());
        sb.append(", complete = ");
        sb.append(aLambdaS91S0210000_34.z2);
        IMLog.i(str, StringBuilderCache.release(sb));
        if (!((List) aLambdaS91S0210000_34.l0).isEmpty()) {
            SimplePaging simplePaging2 = (SimplePaging) aLambdaS91S0210000_34.l1;
            simplePaging2.LJII -= ((ArrayList) simplePaging2.LJIIL).size();
            SimplePaging simplePaging3 = (SimplePaging) aLambdaS91S0210000_34.l1;
            if (simplePaging3.LJII > 0) {
                simplePaging3.LIZIZ();
            }
            ((ArrayList) ((SimplePaging) aLambdaS91S0210000_34.l1).LJIIL).addAll(0, (List) aLambdaS91S0210000_34.l0);
            SimplePaging simplePaging4 = (SimplePaging) aLambdaS91S0210000_34.l1;
            Object obj = simplePaging4.LIZLLL;
            if (obj != null) {
                ((C1716010ueC) obj).LIZIZ(((List) aLambdaS91S0210000_34.l0).size(), simplePaging4.LJIIL);
            }
        } else {
            Object obj2 = ((SimplePaging) aLambdaS91S0210000_34.l1).LIZLLL;
            if (obj2 != null) {
                ((C1716010ueC) obj2).LIZIZ(0, new ArrayList());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0210000_34(EmojiDetailParams emojiDetailParams, EmojiDetailParams emojiDetailParams2, boolean z, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = emojiDetailParams;
        this.z2 = emojiDetailParams2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0210000_34(ChatRoomJsRuntimeLogic chatRoomJsRuntimeLogic, boolean z, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = chatRoomJsRuntimeLogic;
        this.z2 = z;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0210000_34(SimplePaging simplePaging, SimplePaging<Object> simplePaging2, boolean z, List<Object> list) {
        super(0);
        this.$t = list;
        this.l1 = simplePaging;
        this.z2 = simplePaging2;
        this.l0 = z;
    }
}

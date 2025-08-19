package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard;

import X.C1732790v5G;
import X.C20201213uJ;
import X.C2121808Cv;
import X.C2121908Cw;
import X.C2249761Cup;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI$setOnClickListener$1$3", f = "TextWebLinkCardCellLogic.kt", i = {0}, l = {725}, m = "invokeSuspend", n = {"aidToMsg"}, s = {"L$0"})
/* loaded from: classes29.dex */
public final class TextWebLinkCardCellUI$setOnClickListener$1$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $msg;
    public final /* synthetic */ C2249761Cup $webLinkCardContent;
    public Object L$0;
    public int label;
    public final /* synthetic */ TextWebLinkCardCellUI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextWebLinkCardCellUI$setOnClickListener$1$3(Message message, TextWebLinkCardCellUI textWebLinkCardCellUI, C2249761Cup c2249761Cup, Continuation<? super TextWebLinkCardCellUI$setOnClickListener$1$3> continuation) {
        super(2, continuation);
        this.$msg = message;
        this.this$0 = textWebLinkCardCellUI;
        this.$webLinkCardContent = c2249761Cup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TextWebLinkCardCellUI$setOnClickListener$1$3(this.$msg, this.this$0, this.$webLinkCardContent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        List listListOf;
        ArrayList<C2121908Cw> arrayListLIZIZ;
        Object next;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                listListOf = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Map<String, String> localExt = this.$msg.getLocalExt();
            if (localExt != null) {
                str = localExt.get("msg_text_web_video_link_aweme_id");
            } else {
                str = null;
            }
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(str, this.$msg));
            ArrayList arrayList = new ArrayList();
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                Object first = ((Pair) it.next()).getFirst();
                if (first != null) {
                    arrayList.add(first);
                }
            }
            List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDistinct, 10));
            Iterator it2 = listDistinct.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new C20201213uJ((String) it2.next(), 0, 0, 0, null));
            }
            TextWebLinkCardCellUI textWebLinkCardCellUI = this.this$0;
            C2249761Cup c2249761Cup = this.$webLinkCardContent;
            if (c2249761Cup != null) {
                c2249761Cup.LJIIJJI = System.currentTimeMillis();
            } else {
                c2249761Cup = null;
            }
            textWebLinkCardCellUI.saveWebCardInfoToLocalExt(c2249761Cup, this.$msg);
            ChatRoomApiKt.LIZ.getClass();
            ChatRoomApiKt chatRoomApiKtLIZ = ChatRoomApiKt.Companion.LIZ();
            String strLJIIJJI = GsonUtil.LJIIJJI(arrayList2);
            this.L$0 = listListOf;
            this.label = 1;
            obj = chatRoomApiKtLIZ.requestVideoSafetyCheck(strLJIIJJI, "link_video_chat_polling", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C2121808Cv c2121808Cv = (C2121808Cv) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextWebLinkCardViewHolder yyyyyyyyy req auth video ");
        sb.append(c2121808Cv.LIZ());
        IMLog.LIZ(StringBuilderCache.release(sb));
        ArrayList<C2121908Cw> arrayListLIZIZ2 = c2121808Cv.LIZIZ();
        if (arrayListLIZIZ2 != null) {
            Message message = this.$msg;
            Iterator<C2121908Cw> it3 = arrayListLIZIZ2.iterator();
            while (it3.hasNext()) {
                C2121908Cw next2 = it3.next();
                Iterator it4 = listListOf.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (Intrinsics.areEqual(((Pair) next).getFirst(), next2.LIZ())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair pair = (Pair) next;
                if (pair != null) {
                    if (next2.LIZIZ() != 0) {
                        AwemeFilter awemeFilter = new AwemeFilter((String) pair.getFirst(), 8);
                        C1732790v5G.LIZ.getClass();
                        C1732790v5G.LJIIJ(message, awemeFilter, null, "link_video_req");
                    } else {
                        C1732790v5G.LIZ.getClass();
                        C1732790v5G.LJIIJ(message, null, null, "link_video_req");
                    }
                }
            }
        }
        if (c2121808Cv.LIZJ() == 0 && (arrayListLIZIZ = c2121808Cv.LIZIZ()) != null && arrayListLIZIZ.size() == 0) {
            C1732790v5G c1732790v5G = C1732790v5G.LIZ;
            Message message2 = this.$msg;
            c1732790v5G.getClass();
            C1732790v5G.LJIIJ(message2, null, null, "link_video_req");
        }
        return Unit.INSTANCE;
    }
}

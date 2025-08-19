package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect;

import X.C0MY8;
import X.C0MY9;
import X.C0MYA;
import X.C1731120v2Z;
import X.C1731290v2q;
import X.C1741480vJH;
import X.C1745020vOz;
import X.C1754620veT;
import X.InterfaceC1728110uxi;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatServiceLogicOptExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class GifCollectServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final InterfaceC1728110uxi c;
    public final SessionInfo d;
    public final Context e;
    public final ReadOnlyProperty f;
    public final C0MYA g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData<Long> i;
    public C0MY9 j;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final boolean needFirstFrameOpt() {
        return IMEnterChatServiceLogicOptExp.LIZ();
    }

    public final ListLogicApi LJIIZILJ() {
        return (ListLogicApi) this.f.getValue(this, k[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void doLogicAfterFirstFrame() {
        C0MY9 c0my9 = new C0MY9(this);
        this.j = c0my9;
        this.g.LIZIZ(c0my9);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        C0MY9 c0my9 = this.j;
        if (c0my9 != null) {
            this.g.LIZ(c0my9);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GifCollectServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        LJIIZILJ().registerMessageListener(new C0MY8(this), false);
        C0MY9 c0my9 = new C0MY9(this);
        this.j = c0my9;
        this.g.LIZIZ(c0my9);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onCreateOpt() {
        super.onCreateOpt();
        LJIIZILJ().registerMessageListener(new C0MY8(this), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GifCollectServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = ripsContext;
        this.d = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.e = (Context) getInjectionAware().get(Context.class, null);
        this.f = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        EmojiServiceProxy.get().LJIILLIIL();
        this.g = C1741480vJH.LIZ;
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
    }

    public final void LJIJ(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Message message = (Message) it.next();
            if (message.getMsgType() == 5 || message.getMsgType() == 51) {
                if (!message.isRecalled() && !message.isDeleted() && !CommonExtKt.LJJJLL(message) && !C1731290v2q.LJIIL(message) && message.isSelf()) {
                    this.i.setValue(Long.valueOf(message.getIndex()));
                    return;
                }
            }
        }
    }

    public final void LJIILLIIL(EmojiContent emojiContent, Message message) {
        String str;
        String str2;
        String uri;
        if (message == null || emojiContent == null) {
            return;
        }
        if (emojiContent.getType() == 501 && (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT || message.getConversationType() == IMEnum.ConversationType.THREAD_CHAT)) {
            EmojiServiceProxy.get().LJIILLIIL();
            if (C1741480vJH.LIZ.LJIILL()) {
                C1745020vOz.LJII(this.e, R.string.__res_0x7f113eaf, 0, 12);
                return;
            }
        }
        EmojiServiceProxy.get().LJIILLIIL();
        C1741480vJH c1741480vJH = C1741480vJH.LIZ;
        if (c1741480vJH.LJIIIIZZ()) {
            C1745020vOz.LIZIZ(this.e, R.string.__res_0x7f1143b7, 1, 8);
            return;
        }
        if (this.d.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        HashMap map = new HashMap();
        map.put("conversation_id", message.getConversationId());
        if (this.d.getFromHalfScreen()) {
            str2 = "chat_half";
        } else {
            str2 = "chat";
        }
        map.put("enter_from", str2);
        C1731120v2Z.LIZJ(emojiContent, C1754620veT.LJ(message.getConversationId()), str, "click_im_emoji_add_button", map);
        long imageId = emojiContent.getImageId();
        UrlModel url = emojiContent.getUrl();
        if (url != null) {
            uri = url.getUri();
        } else {
            uri = null;
        }
        EmojiServiceProxy.get().LJIILLIIL();
        boolean z = !c1741480vJH.LJIILJJIL(imageId, uri);
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        EmojiBusinessMobHelper.LJIILL("click_im_emoji_add_button", z);
    }
}
